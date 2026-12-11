// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hf8 extends e implements nu7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final hw1 I;
    public byte J;
    public boolean K;
    public o8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public c8[] N;
    public FrameLayout O;
    public vw3 P;
    public u76 Q;
    public ImageView R;
    public ff8 S;
    public vb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public gf8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final dq e;
    public final wx4 f;
    public boolean h;
    public byte n;
    public ye9 r;
    public t82 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public hf8(int i, boolean z, boolean z2, hw1 hw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new dq((byte) 4);
        this.f = new wx4(new WeakReference(this), new dc8((byte) 3));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = hw1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void a0(lt6 lt6Var) {
        if (lt6Var != null) {
            vg8 vg8Var = new vg8(0, lt6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            vg8Var.d = text;
            vw3 vw3Var = vg8Var.e0;
            if (vw3Var != null) {
                vw3Var.setText(text);
            }
            vg8Var.t0 = new w64((Object) this, (byte) 25);
            vg8Var.l0(this.J, this.K);
            presentFragment(vg8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (!z) {
            vg8 vg8Var2 = new vg8(0, lt6Var, hashMap, arrayList, b, z2, this.I, false);
            Editable text2 = this.P.getText();
            this.a = text2;
            vg8Var2.d = text2;
            vw3 vw3Var2 = vg8Var2.e0;
            if (vw3Var2 != null) {
                vw3Var2.setText(text2);
            }
            vg8Var2.t0 = new ef8(this, hashMap, arrayList, (byte) 0);
            vg8Var2.l0(this.J, this.K);
            presentFragment(vg8Var2);
            return;
        }
        dh8 dh8Var = new dh8(hashMap, arrayList, b, z2, this.I);
        Editable text3 = this.P.getText();
        this.a = text3;
        vg8 vg8Var3 = dh8Var.a;
        if (vg8Var3 != null) {
            vg8Var3.d = text3;
            vw3 vw3Var3 = vg8Var3.e0;
            if (vw3Var3 != null) {
                vw3Var3.setText(text3);
            }
        }
        byte b2 = 1;
        ef8 ef8Var = new ef8(this, hashMap, arrayList, b2);
        vg8Var3.t0 = ef8Var;
        vg8 vg8Var4 = dh8Var.b;
        vg8Var4.t0 = ef8Var;
        vg8Var3.u0 = new tf8(dh8Var, b2);
        vg8Var4.u0 = new fj4((Object) dh8Var, (byte) 27);
        byte b3 = this.J;
        boolean z3 = this.K;
        vg8Var3.l0(b3, z3);
        vg8Var4.l0(b3, z3);
        presentFragment(dh8Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.da));
    }

    public final void b0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.Y == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            hfa hfaVar = new hfa();
            arrayList2.add(hfaVar);
            if (obj instanceof vt6) {
                vt6 vt6Var = (vt6) obj;
                String str = vt6Var.h;
                if (str != null) {
                    hfaVar.c = str;
                } else {
                    hfaVar.c = vt6Var.I;
                }
                hfaVar.e = vt6Var.c;
                hfaVar.f = vt6Var.g;
                hfaVar.k = vt6Var.s;
                hfaVar.o = vt6Var.b;
                CharSequence charSequence = vt6Var.a;
                hfaVar.d = charSequence != null ? charSequence.toString() : null;
                hfaVar.i = vt6Var.n;
                hfaVar.j = vt6Var.r;
                hfaVar.h = vt6Var.x;
            } else if (obj instanceof zt6) {
                zt6 zt6Var = (zt6) obj;
                String str2 = zt6Var.h;
                if (str2 != null) {
                    hfaVar.c = str2;
                } else {
                    hfaVar.l = zt6Var;
                }
                hfaVar.e = zt6Var.c;
                hfaVar.f = zt6Var.g;
                hfaVar.k = zt6Var.s;
                CharSequence charSequence2 = zt6Var.I;
                hfaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                hfaVar.i = zt6Var.n;
                hfaVar.j = zt6Var.r;
                hfaVar.h = zt6Var.x;
                TLRPC.BotInlineResult botInlineResult = zt6Var.N;
                if (botInlineResult != null && zt6Var.H) {
                    hfaVar.m = botInlineResult;
                    hfaVar.n = zt6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.Y.i(arrayList2);
    }

    public final void c0(boolean z) {
        if (z == (this.O.getTag() != null)) {
            return;
        }
        this.O.setTag(z ? 1 : null);
        if (this.P.getEditText().isFocused()) {
            am.w1(this.P.getEditText());
        }
        this.P.m(true);
        FrameLayout frameLayout = this.O;
        if (z) {
            frameLayout.setVisibility(0);
            this.Q.setVisibility(0);
        } else {
            frameLayout.setVisibility(4);
            this.Q.setVisibility(4);
        }
        this.Q.setScaleX(z ? 1.0f : 0.2f);
        this.Q.setScaleY(z ? 1.0f : 0.2f);
        this.Q.setAlpha(z ? 1.0f : 0.0f);
        this.T.setScaleX(z ? 1.0f : 0.2f);
        this.T.setScaleY(z ? 1.0f : 0.2f);
        this.T.setAlpha(z ? 1.0f : 0.0f);
        this.O.setTranslationY(z ? 0.0f : am.M(48.0f));
        this.U.setTranslationY(z ? 0.0f : am.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = jwb.h5;
        hxb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = jwb.j5;
        hxb.l(aVar2, 5, i2, null);
        hxb.l(this.actionBar, 1, i2, null);
        hxb.l(this.actionBar, 3, jwb.I5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 18));
        s6 x = this.actionBar.x();
        if (this.F) {
            x.a(2, R.drawable.outline_header_search).setContentDescription(jh6.M0(2131745492, null));
        }
        t7 a = x.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(jh6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, jh6.M0(2131747454, null));
        ff8 ff8Var = new ff8(this, context);
        this.S = ff8Var;
        hxb.h(i, null, ff8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(jh6.M0(2131750439, null));
        ye9 ye9Var = new ye9(context, null);
        this.r = ye9Var;
        ye9Var.setPadding(am.M(6.0f), am.M(4.0f), am.M(6.0f), am.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new pa6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, b1f.e(-1, -1, 51));
        ye9 ye9Var2 = this.r;
        t82 t82Var = new t82(this, context, (byte) 9);
        this.s = t82Var;
        ye9Var2.setAdapter(t82Var);
        hxb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        byte b = 8;
        this.x.setVisibility(8);
        this.x.setText(jh6.M0(2131747842, null));
        this.S.addView(this.x, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        byte b2 = 14;
        this.x.setOnTouchListener(new y52((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, b1f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.U.setTranslationY(am.M(48.0f));
        this.S.addView(this.U, b1f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        hxb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(am.M(48.0f));
        this.S.addView(this.O, b1f.e(-1, 48, 83));
        this.O.setOnTouchListener(new y52((byte) 15));
        vw3 vw3Var = this.P;
        if (vw3Var != null) {
            vw3Var.q();
        }
        this.P = new vw3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(li7.s1(djc.t0).H0())});
        this.P.setHint(jh6.M0(2131754447, null));
        hw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        u76 u76Var = new u76((byte) 7, context, this);
        this.Q = u76Var;
        u76Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, b1f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(jwb.h0(am.M(56.0f), jwb.x0(null, jwb.S5, false), jwb.x0(null, jwb.T5, false)));
        this.R.setImageResource(R.drawable.attach_send);
        this.R.setImportantForAccessibility(2);
        hxb.s(this.R, jwb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new rj(b));
        this.Q.addView(this.R, b1f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new fb7(this, b2));
        this.R.setOnLongClickListener(new xt(this, b));
        float M = am.M(12.0f);
        TextPaint textPaint = this.V;
        textPaint.setTextSize(M);
        textPaint.setTypeface(am.o());
        vb vbVar = new vb((byte) 25, context, this);
        this.T = vbVar;
        vbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, b1f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.E != 0) {
            this.P.setVisibility(8);
        }
        if (this.h && ((arrayList = this.d) == null || arrayList.isEmpty())) {
            this.w.setVisibility(0);
            this.r.setEmptyView(null);
        } else {
            this.w.setVisibility(8);
            this.r.setEmptyView(this.x);
        }
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.X9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        vw3 vw3Var = this.P;
        if (vw3Var == null || !vw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        vw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ye9 ye9Var = this.r;
        if (ye9Var != null) {
            ye9Var.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        zx4 a = zx4.a();
        ArrayList arrayList2 = a.c;
        wx4 wx4Var = this.f;
        if (!arrayList2.contains(wx4Var)) {
            arrayList2.add(wx4Var);
        }
        vx4 vx4Var = a.d;
        df8 df8Var = new df8(this, 0 == true ? 1 : 0);
        dq dqVar = this.e;
        dqVar.q(vx4Var, df8Var);
        if (((vx4) dqVar.b) != null) {
            byte b = this.E;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.F) ? (ArrayList) dqVar.e : (ArrayList) dqVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        ru7.f(this.currentAccount).b(this, ru7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        vw3 vw3Var = this.P;
        if (vw3Var != null) {
            vw3Var.q();
        }
        zx4.a().c(this.f);
        ru7.f(this.currentAccount).n(this, ru7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.s;
        if (t82Var != null) {
            t82Var.f();
        }
        vw3 vw3Var = this.P;
        if (vw3Var != null) {
            vw3Var.v();
        }
        ye9 ye9Var = this.r;
        if (ye9Var != null) {
            ye9Var.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 7));
        }
    }
}
