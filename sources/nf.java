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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf implements md, ll3, gxb, ResultCallback {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nf(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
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
                        TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = M0.title;
                        if (str != null && str.equals(obj3)) {
                            pdVar.dismiss();
                            break;
                        } else {
                            M0.title = obj3;
                            es7.f(i2).k(2, 16);
                            zg7.s1(i2).A(j2, obj3, null);
                            es7.e().k(es7.S4, 3, Long.valueOf(j));
                        }
                    } else {
                        TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(j));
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
                            pdVar.dismiss();
                            break;
                        } else {
                            TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                            updateprofile.flags = 3;
                            updateprofile.first_name = obj4;
                            X1.first_name = obj4;
                            updateprofile.last_name = obj5;
                            X1.last_name = obj5;
                            TLRPC.User X12 = zg7.s1(i2).X1(Long.valueOf(ygc.h(i2).e()));
                            if (X12 != null) {
                                X12.first_name = updateprofile.first_name;
                                X12.last_name = updateprofile.last_name;
                            }
                            ygc.h(i2).u(true);
                            es7.f(i2).k(47, new Object[0]);
                            es7.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ng2(b2));
                            es7.e().k(es7.S4, 3, Long.valueOf(j));
                        }
                    }
                    pdVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = zg7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new cx0(i2, b2), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                es7.f(i2).k(es7.Z4, new Object[0]);
                hw6.d0(i2).l2(hw6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        xwb xwbVar = (xwb) this.d;
        dg2 dg2Var = (dg2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = dg2Var.b;
        if (drawable instanceof nl7) {
            nl7 nl7Var = (nl7) drawable;
            nl7Var.u(this.b >= 0 ? 100 : -100, xwb.f((Bitmap) pair.second));
            nl7Var.v(xwbVar.M);
        }
        xwbVar.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        boolean z3;
        Activity activity;
        String str;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.Chat chat2;
        rl3 rl3Var2 = (rl3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((oj7) arrayList.get(0)).a;
        Activity parentActivity = rl3Var2.getParentActivity();
        final int i3 = this.b;
        final ou0 ou0Var = new ou0(r5cVar, rl3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        zg7 s1 = zg7.s1(i3);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        if (j >= 0) {
            TLRPC.User X1 = zg7.s1(i3).X1(Long.valueOf(j));
            str = mhc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                tu0.a(parentActivity, i3, j2, j, botVerifierSettings, ou0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            chat2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = zg7.s1(i3).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                tu0.a(activity, i3, j2, j, botVerifierSettings, ou0Var);
                return true;
            }
            i3 = i3;
            chat = M0;
            user = null;
            chat2 = M0;
        }
        boolean z4 = z3;
        final ky0 i4 = op8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = wt2.m(activity, z4 ? 1 : 0);
        TLRPC.User user2 = user;
        TLRPC.Chat chat3 = chat;
        m.setPadding(ol.M(16.0f), ol.M(20.0f), ol.M(16.0f), ol.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = ol.M(28.0f);
        int M2 = ol.M(28.0f);
        int i5 = xtb.Ti;
        ShapeDrawable c0 = xtb.c0(M, M2, xtb.w0(null, i5, false));
        rub M3 = vub.M(i5);
        frameLayout.setBackground(c0);
        vub.j(frameLayout, c0, M3, null, null);
        af0 af0Var = new af0(activity);
        af0Var.setRoundRadius(ol.M(28.0f));
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.k(chat2);
        af0Var.g(chat2, oc0Var);
        frameLayout.addView(af0Var, tye.e(28, 28, 51));
        af0 af0Var2 = new af0(activity);
        af0Var2.setEmojiColorFilter(new PorterDuffColorFilter(xtb.w0(null, xtb.z9, false), PorterDuff.Mode.SRC_IN));
        af0Var2.setAnimatedEmojiDrawable(dm.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(af0Var2, tye.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        ura uraVar = new ura(activity);
        vub.W(uraVar, xtb.j5, null);
        uraVar.setTextSize(13);
        uraVar.setEllipsizeByGradient(true);
        uraVar.l(str, false);
        uraVar.setWidthWrapContent(true);
        frameLayout.addView(uraVar, tye.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, tye.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i6 = xtb.G6;
        vub.X(textView, i6, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (mhc.v(user2)) {
            textView.setText(pf6.M0(2131752901, null));
        } else if (user2 != null) {
            textView.setText(pf6.M0(2131752894, null));
        } else if (ne2.V(chat3)) {
            textView.setText(pf6.M0(2131752900, null));
        } else {
            textView.setText(pf6.M0(2131752896, null));
        }
        textView.setTypeface(ol.o());
        m.addView(textView, tye.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        vub.X(textView2, i6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        es7.i(textView2);
        textView2.setText(sx3.m(ol.T2(pf6.a0(null, null, 2131752895, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, tye.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = zg7.s1(i3).l4.O2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final iz7 iz7Var = new iz7(activity, null);
        iz7Var.setForceForceUseCenter(true);
        iz7Var.setText(pf6.M0(2131752899, null));
        iz7Var.setLeftPadding(ol.M(2.0f));
        vub.X(editTextBoldCursor, i6, null);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        vub.C(editTextBoldCursor, xtb.lg, null);
        vub.l(editTextBoldCursor, 36, xtb.mg, null);
        editTextBoldCursor.setGravity(pf6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new pu0(iz7Var, editTextBoldCursor, (byte) 0));
        iz7Var.e(editTextBoldCursor);
        iz7Var.addView(editTextBoldCursor, tye.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(iz7Var, tye.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new ni());
        editTextBoldCursor.addTextChangedListener(new su0(editTextBoldCursor, f, iz7Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            iz7Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            vub.X(textView3, xtb.B6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(pf6.M0(j >= 0 ? 2131752898 : 2131752897, null));
            textView3.setPadding(ol.M(14.0f), ol.M(7.0f), ol.M(14.0f), ol.M(27.0f));
            m.addView(textView3, tye.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), tye.c(12.0f, -1));
        }
        final a61 a61Var = new a61(null, activity, true);
        a61Var.i(textView.getText(), false, true);
        m.addView(a61Var, tye.o(-1, 48));
        i4.N = m;
        a61Var.setOnClickListener(new View.OnClickListener() { // from class: qu0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a61 a61Var2 = a61.this;
                if (a61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    iz7 iz7Var2 = iz7Var;
                    iz7Var2.a(1.0f);
                    ol.B3(-6.0f, iz7Var2, null);
                    return;
                }
                a61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i7 = i3;
                setcustomverification.bot = zg7.s1(i7).o1(j2);
                setcustomverification.peer = zg7.s1(i7).j1(j);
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
                ConnectionsManager.getInstance(i7).sendRequest(setcustomverification, new co0(a61Var2, i4, ou0Var, (byte) 6));
            }
        });
        i4.O0 = true;
        i4.P0 = true;
        i4.show();
        return true;
    }

    @Override // gxb
    public final void run() {
        jq6 jq6Var = (jq6) this.d;
        jq6Var.e1.set(((ic3) jq6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ nf(rl3 rl3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = rl3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ nf(jq6 jq6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = jq6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ nf(xwb xwbVar, long j, dg2 dg2Var, int i) {
        this.d = xwbVar;
        this.c = j;
        this.e = dg2Var;
        this.b = i;
    }

    public /* synthetic */ nf(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
