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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah implements ve, tp3, fvd, ResultCallback {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ah(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override // tp3
    public final boolean I() {
        return false;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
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
                        TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = O0.title;
                        if (str != null && str.equals(obj3)) {
                            dfVar.dismiss();
                            break;
                        } else {
                            O0.title = obj3;
                            e38.f(i2).k(2, 16);
                            kq7.w1(i2).A(j2, obj3, null);
                            e38.e().k(e38.Y4, 3, Long.valueOf(j));
                        }
                    } else {
                        TLRPC.User b22 = kq7.w1(i2).b2(Long.valueOf(j));
                        String obj4 = editText.getText().toString();
                        String obj5 = editText2.getText().toString();
                        String str2 = b22.first_name;
                        String str3 = b22.last_name;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (str2.equals(obj4) && str3.equals(obj5)) {
                            dfVar.dismiss();
                            break;
                        } else {
                            fvc fvcVar = new fvc();
                            fvcVar.first_name = obj4;
                            b22.first_name = obj4;
                            fvcVar.last_name = obj5;
                            b22.last_name = obj5;
                            TLRPC.User b23 = kq7.w1(i2).b2(Long.valueOf(mfe.h(i2).e()));
                            if (b23 != null) {
                                b23.first_name = fvcVar.first_name;
                                b23.last_name = fvcVar.last_name;
                            }
                            mfe.h(i2).u(true);
                            e38.f(i2).k(49, new Object[0]);
                            e38.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(fvcVar, new cj2(b2));
                            e38.e().k(e38.Y4, 3, Long.valueOf(j));
                        }
                    }
                    dfVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                tbd tbdVar = new tbd();
                tbdVar.bot = kq7.w1(i2).s1(j);
                tbdVar.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tbdVar, new vy0(i2, b2), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                e38.f(i2).k(e38.f5, new Object[0]);
                q57.e0(i2).m2(q57.i2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        wud wudVar = (wud) this.d;
        si2 si2Var = (si2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = si2Var.b;
        if (drawable instanceof zu7) {
            zu7 zu7Var = (zu7) drawable;
            zu7Var.v(this.b >= 0 ? 100 : -100, wud.f((Bitmap) pair.second));
            zu7Var.w(wudVar.P);
        }
        wudVar.invalidate();
    }

    @Override // fvd
    public final void run() {
        d07 d07Var = (d07) this.d;
        d07Var.h1.set(((of3) d07Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tp3
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        boolean z3;
        Activity activity;
        String str;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.Chat chat2;
        zp3 zp3Var2 = (zp3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((zs7) arrayList.get(0)).a;
        Activity parentActivity = zp3Var2.getParentActivity();
        final int i3 = this.b;
        final hw0 hw0Var = new hw0(u3eVar, zp3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        kq7 w1 = kq7.w1(i3);
        final long j2 = this.c;
        w1.b2(Long.valueOf(j2));
        if (j >= 0) {
            TLRPC.User b2 = kq7.w1(i3).b2(Long.valueOf(j));
            str = zfe.l(b2);
            z3 = true;
            if (b2.bot_verification_icon == botVerifierSettings.icon) {
                mw0.a(parentActivity, i3, j2, j, botVerifierSettings, hw0Var);
                return true;
            }
            activity = parentActivity;
            user = b2;
            chat = null;
            chat2 = b2;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            if (O0.bot_verification_icon == botVerifierSettings.icon) {
                mw0.a(activity, i3, j2, j, botVerifierSettings, hw0Var);
                return true;
            }
            i3 = i3;
            chat = O0;
            user = null;
            chat2 = O0;
        }
        boolean z4 = z3;
        final d01 j3 = g19.j(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = kl4.m(activity, z4 ? 1 : 0);
        TLRPC.User user2 = user;
        TLRPC.Chat chat3 = chat;
        m.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = an.M(28.0f);
        int M2 = an.M(28.0f);
        int i4 = ord.Li;
        ShapeDrawable a0 = ord.a0(M, M2, ord.v0(null, i4, false));
        msd M3 = qsd.M(i4);
        frameLayout.setBackground(a0);
        qsd.j(frameLayout, a0, M3, null, null);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(28.0f));
        je0 je0Var = new je0((krd) null);
        je0Var.k(chat2);
        vg0Var.g(chat2, je0Var);
        frameLayout.addView(vg0Var, tzg.e(28, 28, 51));
        vg0 vg0Var2 = new vg0(activity);
        vg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.t9, false), PorterDuff.Mode.SRC_IN));
        vg0Var2.setAnimatedEmojiDrawable(pn.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(vg0Var2, tzg.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        i5b i5bVar = new i5b(activity);
        qsd.W(i5bVar, ord.d5, null);
        i5bVar.setTextSize(13);
        i5bVar.setEllipsizeByGradient(true);
        i5bVar.l(str, false);
        i5bVar.setWidthWrapContent(true);
        frameLayout.addView(i5bVar, tzg.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, tzg.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i5 = ord.A6;
        qsd.X(textView, i5, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (zfe.v(user2)) {
            textView.setText(qo6.M0(2131752871, null));
        } else if (user2 != null) {
            textView.setText(qo6.M0(2131752864, null));
        } else if (yg2.V(chat3)) {
            textView.setText(qo6.M0(2131752870, null));
        } else {
            textView.setText(qo6.M0(2131752866, null));
        }
        textView.setTypeface(an.o());
        m.addView(textView, tzg.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        qsd.X(textView2, i5, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        e38.i(textView2);
        textView2.setText(p24.m(an.X2(qo6.a0(null, null, 2131752865, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, tzg.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = kq7.w1(i3).r4.W2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final wa8 wa8Var = new wa8(activity, null);
        wa8Var.setForceForceUseCenter(true);
        wa8Var.setText(qo6.M0(2131752869, null));
        wa8Var.setLeftPadding(an.M(2.0f));
        qsd.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        qsd.C(editTextBoldCursor, ord.fg, null);
        qsd.l(editTextBoldCursor, 36, ord.gg, null);
        editTextBoldCursor.setGravity(qo6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new iw0(wa8Var, editTextBoldCursor, (byte) 0));
        wa8Var.e(editTextBoldCursor);
        wa8Var.addView(editTextBoldCursor, tzg.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(wa8Var, tzg.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new ak());
        editTextBoldCursor.addTextChangedListener(new lw0(editTextBoldCursor, f, wa8Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            wa8Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            qsd.X(textView3, ord.v6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(qo6.M0(j >= 0 ? 2131752868 : 2131752867, null));
            textView3.setPadding(an.M(14.0f), an.M(7.0f), an.M(14.0f), an.M(27.0f));
            m.addView(textView3, tzg.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), tzg.c(12.0f, -1));
        }
        final z71 z71Var = new z71(null, activity, true);
        z71Var.i(textView.getText(), false, true);
        m.addView(z71Var, tzg.o(-1, 48));
        j3.Q = m;
        z71Var.setOnClickListener(new View.OnClickListener() { // from class: jw0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z71 z71Var2 = z71.this;
                if (z71Var2.U) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    wa8 wa8Var2 = wa8Var;
                    wa8Var2.a(1.0f);
                    an.F3(-6.0f, wa8Var2, null);
                    return;
                }
                z71Var2.setLoading(true);
                txc txcVar = new txc();
                txcVar.enabled = true;
                int i6 = i3;
                txcVar.bot = kq7.w1(i6).s1(j2);
                txcVar.peer = kq7.w1(i6).n1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        txcVar.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    txcVar.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i6).sendRequest(txcVar, new aq0(z71Var2, j3, hw0Var, (byte) 6));
            }
        });
        j3.R0 = true;
        j3.S0 = true;
        j3.show();
        return true;
    }

    @Override // tp3
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ ah(zp3 zp3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = zp3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ ah(d07 d07Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = d07Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ ah(wud wudVar, long j, si2 si2Var, int i) {
        this.d = wudVar;
        this.c = j;
        this.e = si2Var;
        this.b = i;
    }

    public /* synthetic */ ah(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
