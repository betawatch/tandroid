// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf implements td, rl3, dzb, ResultCallback {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uf(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override // rl3
    public final boolean F() {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        uyb uybVar = (uyb) this.d;
        ig2 ig2Var = (ig2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = ig2Var.b;
        if (drawable instanceof em7) {
            em7 em7Var = (em7) drawable;
            em7Var.u(this.b >= 0 ? 100 : -100, uyb.f((Bitmap) pair.second));
            em7Var.v(uybVar.M);
        }
        uybVar.invalidate();
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.c;
        int i2 = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj2;
                EditText editText2 = (EditText) obj;
                if (editText.getText() != null) {
                    if (j <= 0) {
                        long j2 = -j;
                        TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = M0.title;
                        if (str != null && str.equals(obj3)) {
                            wdVar.dismiss();
                            break;
                        } else {
                            M0.title = obj3;
                            yt7.f(i2).k(2, 16);
                            qh7.s1(i2).A(j2, obj3, null);
                            yt7.e().k(yt7.U4, 3, Long.valueOf(j));
                        }
                    } else {
                        TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(j));
                        String obj4 = editText.getText().toString();
                        String obj5 = editText2.getText().toString();
                        String str2 = X1.first_name;
                        String str3 = X1.last_name;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (str2.equals(obj4) && str3.equals(obj5)) {
                            wdVar.dismiss();
                            break;
                        } else {
                            TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                            updateprofile.flags = 3;
                            updateprofile.first_name = obj4;
                            X1.first_name = obj4;
                            updateprofile.last_name = obj5;
                            X1.last_name = obj5;
                            TLRPC.User X12 = qh7.s1(i2).X1(Long.valueOf(uic.h(i2).e()));
                            if (X12 != null) {
                                X12.first_name = updateprofile.first_name;
                                X12.last_name = updateprofile.last_name;
                            }
                            uic.h(i2).u(true);
                            yt7.f(i2).k(49, new Object[0]);
                            yt7.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new sg2(b2));
                            yt7.e().k(yt7.U4, 3, Long.valueOf(j));
                        }
                    }
                    wdVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = qh7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new ix0(i2, b2), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                yt7.f(i2).k(yt7.b5, new Object[0]);
                yw6.d0(i2).l2(yw6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // dzb
    public final void run() {
        br6 br6Var = (br6) this.d;
        br6Var.e1.set(((nc3) br6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rl3
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        boolean z3;
        Activity activity;
        String str;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.Chat chat2;
        xl3 xl3Var2 = (xl3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((fk7) arrayList.get(0)).a;
        Activity parentActivity = xl3Var2.getParentActivity();
        final int i3 = this.b;
        final uu0 uu0Var = new uu0(l7cVar, xl3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        qh7 s1 = qh7.s1(i3);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        if (j >= 0) {
            TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(j));
            str = ijc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                zu0.a(parentActivity, i3, j2, j, botVerifierSettings, uu0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            chat2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                zu0.a(activity, i3, j2, j, botVerifierSettings, uu0Var);
                return true;
            }
            i3 = i3;
            chat = M0;
            user = null;
            chat2 = M0;
        }
        boolean z4 = z3;
        final qy0 i4 = er8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout l = gu2.l(activity, z4 ? 1 : 0);
        TLRPC.User user2 = user;
        TLRPC.Chat chat3 = chat;
        l.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(8.0f));
        l.setClipChildren(false);
        l.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = ul.M(28.0f);
        int M2 = ul.M(28.0f);
        int i5 = svb.Ri;
        ShapeDrawable c0 = svb.c0(M, M2, svb.x0(null, i5, false));
        mwb M3 = qwb.M(i5);
        frameLayout.setBackground(c0);
        qwb.j(frameLayout, c0, M3, null, null);
        gf0 gf0Var = new gf0(activity);
        gf0Var.setRoundRadius(ul.M(28.0f));
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(chat2);
        gf0Var.g(chat2, uc0Var);
        frameLayout.addView(gf0Var, n0f.e(28, 28, 51));
        gf0 gf0Var2 = new gf0(activity);
        gf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.z9, false), PorterDuff.Mode.SRC_IN));
        gf0Var2.setAnimatedEmojiDrawable(jm.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(gf0Var2, n0f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        tta ttaVar = new tta(activity);
        qwb.W(ttaVar, svb.j5, null);
        ttaVar.setTextSize(13);
        ttaVar.setEllipsizeByGradient(true);
        ttaVar.l(str, false);
        ttaVar.setWidthWrapContent(true);
        frameLayout.addView(ttaVar, n0f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        l.addView(frameLayout, n0f.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i6 = svb.G6;
        qwb.X(textView, i6, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (ijc.v(user2)) {
            textView.setText(fg6.M0(2131752902, null));
        } else if (user2 != null) {
            textView.setText(fg6.M0(2131752895, null));
        } else if (se2.V(chat3)) {
            textView.setText(fg6.M0(2131752901, null));
        } else {
            textView.setText(fg6.M0(2131752897, null));
        }
        textView.setTypeface(ul.o());
        l.addView(textView, n0f.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        qwb.X(textView2, i6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        yt7.i(textView2);
        textView2.setText(yx3.m(ul.U2(fg6.a0(null, null, 2131752896, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        l.addView(textView2, n0f.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = qh7.s1(i3).n4.Q2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final x08 x08Var = new x08(activity, null);
        x08Var.setForceForceUseCenter(true);
        x08Var.setText(fg6.M0(2131752900, null));
        x08Var.setLeftPadding(ul.M(2.0f));
        qwb.X(editTextBoldCursor, i6, null);
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        qwb.C(editTextBoldCursor, svb.lg, null);
        qwb.l(editTextBoldCursor, 36, svb.mg, null);
        editTextBoldCursor.setGravity(fg6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new vu0(x08Var, editTextBoldCursor, (byte) 0));
        x08Var.e(editTextBoldCursor);
        x08Var.addView(editTextBoldCursor, n0f.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        l.addView(x08Var, n0f.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new ui());
        editTextBoldCursor.addTextChangedListener(new yu0(editTextBoldCursor, f, x08Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            x08Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            qwb.X(textView3, svb.B6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(fg6.M0(j >= 0 ? 2131752899 : 2131752898, null));
            textView3.setPadding(ul.M(14.0f), ul.M(7.0f), ul.M(14.0f), ul.M(27.0f));
            l.addView(textView3, n0f.c(-2.0f, -1));
        } else {
            l.addView(new View(activity), n0f.c(12.0f, -1));
        }
        final g61 g61Var = new g61(null, activity, true);
        g61Var.i(textView.getText(), false, true);
        l.addView(g61Var, n0f.o(-1, 48));
        i4.N = l;
        g61Var.setOnClickListener(new View.OnClickListener() { // from class: wu0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g61 g61Var2 = g61.this;
                if (g61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    x08 x08Var2 = x08Var;
                    x08Var2.a(1.0f);
                    ul.C3(-6.0f, x08Var2, null);
                    return;
                }
                g61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i7 = i3;
                setcustomverification.bot = qh7.s1(i7).o1(j2);
                setcustomverification.peer = qh7.s1(i7).j1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        setcustomverification.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    setcustomverification.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i7).sendRequest(setcustomverification, new io0(g61Var2, i4, uu0Var, (byte) 6));
            }
        });
        i4.O0 = true;
        i4.P0 = true;
        i4.show();
        return true;
    }

    @Override // rl3
    public final boolean u(xl3 xl3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ uf(xl3 xl3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = xl3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ uf(br6 br6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = br6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ uf(uyb uybVar, long j, ig2 ig2Var, int i) {
        this.d = uybVar;
        this.c = j;
        this.e = ig2Var;
        this.b = i;
    }

    public /* synthetic */ uf(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
