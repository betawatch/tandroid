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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah implements ve, sp3, vtd, ResultCallback {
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

    @Override // sp3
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
                        TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = O0.title;
                        if (str != null && str.equals(obj3)) {
                            dfVar.dismiss();
                            break;
                        } else {
                            O0.title = obj3;
                            q28.f(i2).k(2, 16);
                            wp7.w1(i2).A(j2, obj3, null);
                            q28.e().k(q28.Y4, 3, Long.valueOf(j));
                        }
                    } else {
                        TLRPC.User b22 = wp7.w1(i2).b2(Long.valueOf(j));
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
                            xtc xtcVar = new xtc();
                            xtcVar.first_name = obj4;
                            b22.first_name = obj4;
                            xtcVar.last_name = obj5;
                            b22.last_name = obj5;
                            TLRPC.User b23 = wp7.w1(i2).b2(Long.valueOf(aee.h(i2).e()));
                            if (b23 != null) {
                                b23.first_name = xtcVar.first_name;
                                b23.last_name = xtcVar.last_name;
                            }
                            aee.h(i2).u(true);
                            q28.f(i2).k(49, new Object[0]);
                            q28.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(xtcVar, new bj2(b2));
                            q28.e().k(q28.Y4, 3, Long.valueOf(j));
                        }
                    }
                    dfVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                jad jadVar = new jad();
                jadVar.bot = wp7.w1(i2).s1(j);
                jadVar.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(jadVar, new vy0(i2, b2), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                q28.f(i2).k(q28.f5, new Object[0]);
                c57.e0(i2).m2(c57.i2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        mtd mtdVar = (mtd) this.d;
        ri2 ri2Var = (ri2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = ri2Var.b;
        if (drawable instanceof lu7) {
            lu7 lu7Var = (lu7) drawable;
            lu7Var.v(this.b >= 0 ? 100 : -100, mtd.f((Bitmap) pair.second));
            lu7Var.w(mtdVar.P);
        }
        mtdVar.invalidate();
    }

    @Override // vtd
    public final void run() {
        pz6 pz6Var = (pz6) this.d;
        pz6Var.h1.set(((nf3) pz6Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        boolean z3;
        Activity activity;
        String str;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.Chat chat2;
        yp3 yp3Var2 = (yp3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((ls7) arrayList.get(0)).a;
        Activity parentActivity = yp3Var2.getParentActivity();
        final int i3 = this.b;
        final hw0 hw0Var = new hw0(h2eVar, yp3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        wp7 w1 = wp7.w1(i3);
        final long j2 = this.c;
        w1.b2(Long.valueOf(j2));
        if (j >= 0) {
            TLRPC.User b2 = wp7.w1(i3).b2(Long.valueOf(j));
            str = nee.l(b2);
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
            TLRPC.Chat O0 = wp7.w1(i3).O0(Long.valueOf(-j));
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
        final d01 j3 = g09.j(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = jl4.m(activity, z4 ? 1 : 0);
        TLRPC.User user2 = user;
        TLRPC.Chat chat3 = chat;
        m.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = an.M(28.0f);
        int M2 = an.M(28.0f);
        int i4 = fqd.Li;
        ShapeDrawable a0 = fqd.a0(M, M2, fqd.v0(null, i4, false));
        drd M3 = hrd.M(i4);
        frameLayout.setBackground(a0);
        hrd.j(frameLayout, a0, M3, null, null);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(28.0f));
        je0 je0Var = new je0((bqd) null);
        je0Var.k(chat2);
        vg0Var.g(chat2, je0Var);
        frameLayout.addView(vg0Var, hyg.e(28, 28, 51));
        vg0 vg0Var2 = new vg0(activity);
        vg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.t9, false), PorterDuff.Mode.SRC_IN));
        vg0Var2.setAnimatedEmojiDrawable(pn.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(vg0Var2, hyg.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        j4b j4bVar = new j4b(activity);
        hrd.W(j4bVar, fqd.d5, null);
        j4bVar.setTextSize(13);
        j4bVar.setEllipsizeByGradient(true);
        j4bVar.l(str, false);
        j4bVar.setWidthWrapContent(true);
        frameLayout.addView(j4bVar, hyg.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, hyg.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i5 = fqd.A6;
        hrd.X(textView, i5, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (nee.v(user2)) {
            textView.setText(oo6.M0(2131752871, null));
        } else if (user2 != null) {
            textView.setText(oo6.M0(2131752864, null));
        } else if (xg2.V(chat3)) {
            textView.setText(oo6.M0(2131752870, null));
        } else {
            textView.setText(oo6.M0(2131752866, null));
        }
        textView.setTypeface(an.o());
        m.addView(textView, hyg.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        hrd.X(textView2, i5, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        q28.i(textView2);
        textView2.setText(o24.m(an.X2(oo6.a0(null, null, 2131752865, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, hyg.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = wp7.w1(i3).r4.V2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final y98 y98Var = new y98(activity, null);
        y98Var.setForceForceUseCenter(true);
        y98Var.setText(oo6.M0(2131752869, null));
        y98Var.setLeftPadding(an.M(2.0f));
        hrd.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        hrd.C(editTextBoldCursor, fqd.fg, null);
        hrd.l(editTextBoldCursor, 36, fqd.gg, null);
        editTextBoldCursor.setGravity(oo6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new iw0(y98Var, editTextBoldCursor, (byte) 0));
        y98Var.e(editTextBoldCursor);
        y98Var.addView(editTextBoldCursor, hyg.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(y98Var, hyg.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new ak());
        editTextBoldCursor.addTextChangedListener(new lw0(editTextBoldCursor, f, y98Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            y98Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            hrd.X(textView3, fqd.v6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(oo6.M0(j >= 0 ? 2131752868 : 2131752867, null));
            textView3.setPadding(an.M(14.0f), an.M(7.0f), an.M(14.0f), an.M(27.0f));
            m.addView(textView3, hyg.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), hyg.c(12.0f, -1));
        }
        final y71 y71Var = new y71(null, activity, true);
        y71Var.i(textView.getText(), false, true);
        m.addView(y71Var, hyg.o(-1, 48));
        j3.Q = m;
        y71Var.setOnClickListener(new View.OnClickListener() { // from class: jw0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                y71 y71Var2 = y71.this;
                if (y71Var2.U) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    y98 y98Var2 = y98Var;
                    y98Var2.a(1.0f);
                    an.F3(-6.0f, y98Var2, null);
                    return;
                }
                y71Var2.setLoading(true);
                lwc lwcVar = new lwc();
                lwcVar.enabled = true;
                int i6 = i3;
                lwcVar.bot = wp7.w1(i6).s1(j2);
                lwcVar.peer = wp7.w1(i6).n1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        lwcVar.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    lwcVar.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i6).sendRequest(lwcVar, new aq0(y71Var2, j3, hw0Var, (byte) 6));
            }
        });
        j3.R0 = true;
        j3.S0 = true;
        j3.show();
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ ah(yp3 yp3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = yp3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ ah(pz6 pz6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = pz6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ ah(mtd mtdVar, long j, ri2 ri2Var, int i) {
        this.d = mtdVar;
        this.c = j;
        this.e = ri2Var;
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
