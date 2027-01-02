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
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh implements te, xj3, iye, ResultCallback {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bh(int i, long j, efb efbVar, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = efbVar;
        this.e = runnable;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        zxe zxeVar = (zxe) this.d;
        ae2 ae2Var = (ae2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = ae2Var.b;
        if (drawable instanceof gi7) {
            gi7 gi7Var = (gi7) drawable;
            gi7Var.v(this.b >= 0 ? 100 : -100, zxe.f((Bitmap) pair.second));
            gi7Var.w(zxeVar.P);
        }
        zxeVar.invalidate();
    }

    @Override // te
    public final void r(bf bfVar, int i) {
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
                    byte b3 = 2;
                    if (j <= 0) {
                        long j2 = -j;
                        jlb O0 = rd7.w1(i2).O0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = O0.title;
                        if (str != null && str.equals(obj3)) {
                            bfVar.dismiss();
                            break;
                        } else {
                            O0.title = obj3;
                            jq7.f(i2).k(2, 16);
                            rd7.w1(i2).A(j2, obj3, null);
                            jq7.e().k(jq7.Y4, 3, Long.valueOf(j));
                        }
                    } else {
                        w8d b22 = rd7.w1(i2).b2(Long.valueOf(j));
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
                            bfVar.dismiss();
                            break;
                        } else {
                            mzd mzdVar = new mzd();
                            mzdVar.first_name = obj4;
                            b22.first_name = obj4;
                            mzdVar.last_name = obj5;
                            b22.last_name = obj5;
                            w8d b23 = rd7.w1(i2).b2(Long.valueOf(yhf.h(i2).e()));
                            if (b23 != null) {
                                b23.first_name = mzdVar.first_name;
                                b23.last_name = mzdVar.last_name;
                            }
                            yhf.h(i2).u(true);
                            jq7.f(i2).k(49, new Object[0]);
                            jq7.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(mzdVar, new gf1(b3));
                            jq7.e().k(jq7.Y4, 3, Long.valueOf(j));
                        }
                    }
                    bfVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                xfe xfeVar = new xfe();
                xfeVar.bot = rd7.w1(i2).s1(j);
                xfeVar.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(xfeVar, new gx0(i2, b2), 66);
                ((efb) obj2).show_in_side_menu = false;
                jq7.f(i2).k(jq7.f5, new Object[0]);
                ut6.e0(i2).m2(ut6.i2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // iye
    public final void run() {
        jo6 jo6Var = (jo6) this.d;
        jo6Var.h1.set(((y93) jo6Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        boolean z3;
        Activity activity;
        String str;
        jlb jlbVar;
        w8d w8dVar;
        jlb jlbVar2;
        dk3 dk3Var2 = (dk3) this.d;
        final shb shbVar = (shb) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((gg7) arrayList.get(0)).a;
        Activity parentActivity = dk3Var2.getParentActivity();
        final int i3 = this.b;
        final tu0 tu0Var = new tu0(n6fVar, dk3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        rd7 w1 = rd7.w1(i3);
        final long j2 = this.c;
        w1.b2(Long.valueOf(j2));
        if (j >= 0) {
            w8d b2 = rd7.w1(i3).b2(Long.valueOf(j));
            str = hif.l(b2);
            z3 = true;
            if (b2.bot_verification_icon == shbVar.icon) {
                x3h.a(parentActivity, i3, j2, j, shbVar, tu0Var);
                return true;
            }
            activity = parentActivity;
            w8dVar = b2;
            jlbVar = null;
            jlbVar2 = b2;
        } else {
            z3 = true;
            activity = parentActivity;
            jlb O0 = rd7.w1(i3).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            if (O0.bot_verification_icon == shbVar.icon) {
                x3h.a(activity, i3, j2, j, shbVar, tu0Var);
                return true;
            }
            i3 = i3;
            jlbVar = O0;
            w8dVar = null;
            jlbVar2 = O0;
        }
        boolean z4 = z3;
        final ny0 j3 = qm8.j(activity, z4, z4 ? 1 : 0, null);
        LinearLayout n = vd4.n(activity, z4 ? 1 : 0);
        w8d w8dVar2 = w8dVar;
        jlb jlbVar3 = jlbVar;
        n.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
        n.setClipChildren(false);
        n.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pm.M(28.0f);
        int M2 = pm.M(28.0f);
        int i4 = eve.Li;
        ShapeDrawable a0 = eve.a0(M, M2, eve.v0(null, i4, false));
        bwe M3 = fwe.M(i4);
        frameLayout.setBackground(a0);
        fwe.j(frameLayout, a0, M3, null, null);
        vf0 vf0Var = new vf0(activity);
        vf0Var.setRoundRadius(pm.M(28.0f));
        md0 md0Var = new md0((ave) null);
        md0Var.n(jlbVar2);
        vf0Var.h(jlbVar2, md0Var);
        frameLayout.addView(vf0Var, f2i.e(28, 28, 51));
        vf0 vf0Var2 = new vf0(activity);
        vf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.t9, false), PorterDuff.Mode.SRC_IN));
        vf0Var2.setAnimatedEmojiDrawable(en.m(i3, shbVar.icon, null, 3));
        frameLayout.addView(vf0Var2, f2i.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        nka nkaVar = new nka(activity);
        fwe.W(nkaVar, eve.d5, null);
        nkaVar.setTextSize(13);
        nkaVar.setEllipsizeByGradient(true);
        nkaVar.l(str, false);
        nkaVar.setWidthWrapContent(true);
        frameLayout.addView(nkaVar, f2i.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        n.addView(frameLayout, f2i.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i5 = eve.A6;
        fwe.X(textView, i5, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (hif.v(w8dVar2)) {
            textView.setText(md6.M0(2131752871, null));
        } else if (w8dVar2 != null) {
            textView.setText(md6.M0(2131752864, null));
        } else if (lc2.V(jlbVar3)) {
            textView.setText(md6.M0(2131752870, null));
        } else {
            textView.setText(md6.M0(2131752866, null));
        }
        textView.setTypeface(pm.o());
        n.addView(textView, f2i.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        fwe.X(textView2, i5, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        jq7.i(textView2);
        textView2.setText(lw3.m(pm.X2(md6.a0(null, null, 2131752865, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        n.addView(textView2, f2i.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = rd7.w1(i3).r4.X2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final wx7 wx7Var = new wx7(activity, null);
        wx7Var.setForceForceUseCenter(true);
        wx7Var.setText(md6.M0(2131752869, null));
        wx7Var.setLeftPadding(pm.M(2.0f));
        fwe.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        fwe.C(editTextBoldCursor, eve.fg, null);
        fwe.l(editTextBoldCursor, 36, eve.gg, null);
        editTextBoldCursor.setGravity(md6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new uu0(wx7Var, editTextBoldCursor, (byte) 0));
        wx7Var.e(editTextBoldCursor);
        wx7Var.addView(editTextBoldCursor, f2i.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        n.addView(wx7Var, f2i.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new tj());
        editTextBoldCursor.addTextChangedListener(new xu0(editTextBoldCursor, f, wx7Var));
        h1d h1dVar = shbVar.custom_description;
        if (h1dVar != null && !TextUtils.isEmpty(h1dVar.text)) {
            editTextBoldCursor.setText(shbVar.custom_description.text);
            if (!shbVar.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!shbVar.can_modify_custom_description) {
            wx7Var.setVisibility(8);
        }
        if (shbVar.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            fwe.X(textView3, eve.v6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(md6.M0(j >= 0 ? 2131752868 : 2131752867, null));
            textView3.setPadding(pm.M(14.0f), pm.M(7.0f), pm.M(14.0f), pm.M(27.0f));
            n.addView(textView3, f2i.c(-2.0f, -1));
        } else {
            n.addView(new View(activity), f2i.c(12.0f, -1));
        }
        final e61 e61Var = new e61(null, activity, true);
        e61Var.i(textView.getText(), false, true);
        n.addView(e61Var, f2i.o(-1, 48));
        j3.Q = n;
        e61Var.setOnClickListener(new View.OnClickListener() { // from class: vu0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e61 e61Var2 = e61.this;
                if (e61Var2.U) {
                    return;
                }
                shb shbVar2 = shbVar;
                boolean z5 = shbVar2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    wx7 wx7Var2 = wx7Var;
                    wx7Var2.a(1.0f);
                    pm.F3(-6.0f, wx7Var2, null);
                    return;
                }
                e61Var2.setLoading(true);
                y1e y1eVar = new y1e();
                y1eVar.enabled = true;
                int i6 = i3;
                y1eVar.bot = rd7.w1(i6).s1(j2);
                y1eVar.peer = rd7.w1(i6).n1(j);
                if (shbVar2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        h1d h1dVar2 = new h1d();
                        y1eVar.custom_description = h1dVar2;
                        h1dVar2.text = obj;
                    }
                } else {
                    y1eVar.custom_description = shbVar2.custom_description;
                }
                ConnectionsManager.getInstance(i6).sendRequest(y1eVar, new to0(e61Var2, j3, tu0Var, (byte) 6));
            }
        });
        j3.R0 = true;
        j3.S0 = true;
        j3.show();
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    public /* synthetic */ bh(dk3 dk3Var, int i, long j, shb shbVar) {
        this.d = dk3Var;
        this.b = i;
        this.c = j;
        this.e = shbVar;
    }

    public /* synthetic */ bh(jo6 jo6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = jo6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ bh(zxe zxeVar, long j, ae2 ae2Var, int i) {
        this.d = zxeVar;
        this.c = j;
        this.e = ae2Var;
        this.b = i;
    }

    public /* synthetic */ bh(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(bvb bvbVar) {
    }
}
