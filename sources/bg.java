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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg implements wd, vo3, z9c, ResultCallback {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bg(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override // vo3
    public final boolean I() {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        q9c q9cVar = (q9c) this.d;
        xh2 xh2Var = (xh2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = xh2Var.b;
        if (drawable instanceof rt7) {
            rt7 rt7Var = (rt7) drawable;
            rt7Var.v(this.b >= 0 ? 100 : -100, q9c.f((Bitmap) pair.second));
            rt7Var.w(q9cVar.P);
        }
        q9cVar.invalidate();
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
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
                        TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = M0.title;
                        if (str != null && str.equals(obj3)) {
                            eeVar.dismiss();
                            break;
                        } else {
                            M0.title = obj3;
                            v18.f(i2).k(2, 16);
                            ep7.s1(i2).A(j2, obj3, null);
                            v18.e().k(v18.U4, 3, Long.valueOf(j));
                        }
                    } else {
                        TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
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
                            eeVar.dismiss();
                            break;
                        } else {
                            TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                            updateprofile.flags = 3;
                            updateprofile.first_name = obj4;
                            X1.first_name = obj4;
                            updateprofile.last_name = obj5;
                            X1.last_name = obj5;
                            TLRPC.User X12 = ep7.s1(i2).X1(Long.valueOf(ztc.h(i2).e()));
                            if (X12 != null) {
                                X12.first_name = updateprofile.first_name;
                                X12.last_name = updateprofile.last_name;
                            }
                            ztc.h(i2).u(true);
                            v18.f(i2).k(49, new Object[0]);
                            v18.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new hi2(b2));
                            v18.e().k(v18.U4, 3, Long.valueOf(j));
                        }
                    }
                    eeVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = ep7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new by0(i2, b2), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                v18.f(i2).k(v18.b5, new Object[0]);
                l47.d0(i2).l2(l47.i2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // z9c
    public final void run() {
        az6 az6Var = (az6) this.d;
        az6Var.h1.set(((te3) az6Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vo3
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        boolean z3;
        Activity activity;
        String str;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.Chat chat2;
        bp3 bp3Var2 = (bp3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((rr7) arrayList.get(0)).a;
        Activity parentActivity = bp3Var2.getParentActivity();
        final int i3 = this.b;
        final nv0 nv0Var = new nv0(licVar, bp3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        ep7 s1 = ep7.s1(i3);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        if (j >= 0) {
            TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(j));
            str = muc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                sv0.a(parentActivity, i3, j2, j, botVerifierSettings, nv0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            chat2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                sv0.a(activity, i3, j2, j, botVerifierSettings, nv0Var);
                return true;
            }
            i3 = i3;
            chat = M0;
            user = null;
            chat2 = M0;
        }
        boolean z4 = z3;
        final jz0 i4 = wz8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = nk4.m(activity, z4 ? 1 : 0);
        TLRPC.User user2 = user;
        TLRPC.Chat chat3 = chat;
        m.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cm.M(28.0f);
        int M2 = cm.M(28.0f);
        int i5 = j6c.Li;
        ShapeDrawable Z = j6c.Z(M, M2, j6c.v0(null, i5, false));
        i7c M3 = m7c.M(i5);
        frameLayout.setBackground(Z);
        m7c.j(frameLayout, Z, M3, null, null);
        xf0 xf0Var = new xf0(activity);
        xf0Var.setRoundRadius(cm.M(28.0f));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(chat2);
        xf0Var.g(chat2, ld0Var);
        frameLayout.addView(xf0Var, zdf.e(28, 28, 51));
        xf0 xf0Var2 = new xf0(activity);
        xf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.t9, false), PorterDuff.Mode.SRC_IN));
        xf0Var2.setAnimatedEmojiDrawable(rm.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(xf0Var2, zdf.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        t3b t3bVar = new t3b(activity);
        m7c.W(t3bVar, j6c.d5, null);
        t3bVar.setTextSize(13);
        t3bVar.setEllipsizeByGradient(true);
        t3bVar.l(str, false);
        t3bVar.setWidthWrapContent(true);
        frameLayout.addView(t3bVar, zdf.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, zdf.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i6 = j6c.A6;
        m7c.X(textView, i6, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (muc.v(user2)) {
            textView.setText(on6.M0(2131752903, null));
        } else if (user2 != null) {
            textView.setText(on6.M0(2131752896, null));
        } else if (dg2.V(chat3)) {
            textView.setText(on6.M0(2131752902, null));
        } else {
            textView.setText(on6.M0(2131752898, null));
        }
        textView.setTypeface(cm.o());
        m.addView(textView, zdf.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        m7c.X(textView2, i6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        v18.i(textView2);
        textView2.setText(m14.m(cm.V2(on6.a0(null, null, 2131752897, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, zdf.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = ep7.s1(i3).q4.P2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final l98 l98Var = new l98(activity, null);
        l98Var.setForceForceUseCenter(true);
        l98Var.setText(on6.M0(2131752901, null));
        l98Var.setLeftPadding(cm.M(2.0f));
        m7c.X(editTextBoldCursor, i6, null);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        m7c.C(editTextBoldCursor, j6c.fg, null);
        m7c.l(editTextBoldCursor, 36, j6c.gg, null);
        editTextBoldCursor.setGravity(on6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new ov0(l98Var, editTextBoldCursor, (byte) 0));
        l98Var.e(editTextBoldCursor);
        l98Var.addView(editTextBoldCursor, zdf.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(l98Var, zdf.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new bj());
        editTextBoldCursor.addTextChangedListener(new rv0(editTextBoldCursor, f, l98Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            l98Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            m7c.X(textView3, j6c.v6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(on6.M0(j >= 0 ? 2131752900 : 2131752899, null));
            textView3.setPadding(cm.M(14.0f), cm.M(7.0f), cm.M(14.0f), cm.M(27.0f));
            m.addView(textView3, zdf.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), zdf.c(12.0f, -1));
        }
        final f71 f71Var = new f71(null, activity, true);
        f71Var.i(textView.getText(), false, true);
        m.addView(f71Var, zdf.o(-1, 48));
        i4.Q = m;
        f71Var.setOnClickListener(new View.OnClickListener() { // from class: pv0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f71 f71Var2 = f71.this;
                if (f71Var2.U) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    l98 l98Var2 = l98Var;
                    l98Var2.a(1.0f);
                    cm.D3(-6.0f, l98Var2, null);
                    return;
                }
                f71Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i7 = i3;
                setcustomverification.bot = ep7.s1(i7).o1(j2);
                setcustomverification.peer = ep7.s1(i7).j1(j);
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
                ConnectionsManager.getInstance(i7).sendRequest(setcustomverification, new ep0(f71Var2, i4, nv0Var, (byte) 6));
            }
        });
        i4.R0 = true;
        i4.S0 = true;
        i4.show();
        return true;
    }

    @Override // vo3
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ bg(bp3 bp3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = bp3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ bg(az6 az6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = az6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ bg(q9c q9cVar, long j, xh2 xh2Var, int i) {
        this.d = q9cVar;
        this.c = j;
        this.e = xh2Var;
        this.b = i;
    }

    public /* synthetic */ bg(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
