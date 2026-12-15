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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jg8 extends e implements kv7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final gw1 I;
    public byte J;
    public boolean K;
    public o8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public c8[] N;
    public FrameLayout O;
    public jx3 P;
    public q86 Q;
    public ImageView R;
    public hg8 S;
    public wb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public ig8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final eq e;
    public final ky4 f;
    public boolean h;
    public byte n;
    public ag9 r;
    public t82 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public jg8(int i, boolean z, boolean z2, gw1 gw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new eq((byte) 4);
        this.f = new ky4(new WeakReference(this), new fd8((byte) 4));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = gw1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void a0(gu6 gu6Var) {
        byte b = 27;
        if (gu6Var != null) {
            wh8 wh8Var = new wh8(0, gu6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            wh8Var.d = text;
            jx3 jx3Var = wh8Var.e0;
            if (jx3Var != null) {
                jx3Var.setText(text);
            }
            wh8Var.t0 = new pd3(this, b);
            wh8Var.l0(this.J, this.K);
            presentFragment(wh8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b2 = this.E;
        boolean z2 = this.H;
        if (!z) {
            wh8 wh8Var2 = new wh8(0, gu6Var, hashMap, arrayList, b2, z2, this.I, false);
            Editable text2 = this.P.getText();
            this.a = text2;
            wh8Var2.d = text2;
            jx3 jx3Var2 = wh8Var2.e0;
            if (jx3Var2 != null) {
                jx3Var2.setText(text2);
            }
            wh8Var2.t0 = new gg8(this, hashMap, arrayList, (byte) 0);
            wh8Var2.l0(this.J, this.K);
            presentFragment(wh8Var2);
            return;
        }
        ei8 ei8Var = new ei8(hashMap, arrayList, b2, z2, this.I);
        Editable text3 = this.P.getText();
        this.a = text3;
        wh8 wh8Var3 = ei8Var.a;
        if (wh8Var3 != null) {
            wh8Var3.d = text3;
            jx3 jx3Var3 = wh8Var3.e0;
            if (jx3Var3 != null) {
                jx3Var3.setText(text3);
            }
        }
        gg8 gg8Var = new gg8(this, hashMap, arrayList, (byte) 1);
        wh8Var3.t0 = gg8Var;
        wh8 wh8Var4 = ei8Var.b;
        wh8Var4.t0 = gg8Var;
        wh8Var3.u0 = new ul4(ei8Var, b);
        wh8Var4.u0 = new vl4((Object) ei8Var, (byte) 26);
        byte b3 = this.J;
        boolean z3 = this.K;
        wh8Var3.l0(b3, z3);
        wh8Var4.l0(b3, z3);
        presentFragment(ei8Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.X9));
    }

    public final void b0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.Y == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            mga mgaVar = new mga();
            arrayList2.add(mgaVar);
            if (obj instanceof qu6) {
                qu6 qu6Var = (qu6) obj;
                String str = qu6Var.h;
                if (str != null) {
                    mgaVar.c = str;
                } else {
                    mgaVar.c = qu6Var.I;
                }
                mgaVar.e = qu6Var.c;
                mgaVar.f = qu6Var.g;
                mgaVar.k = qu6Var.s;
                mgaVar.o = qu6Var.b;
                CharSequence charSequence = qu6Var.a;
                mgaVar.d = charSequence != null ? charSequence.toString() : null;
                mgaVar.i = qu6Var.n;
                mgaVar.j = qu6Var.r;
                mgaVar.h = qu6Var.x;
            } else if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                String str2 = uu6Var.h;
                if (str2 != null) {
                    mgaVar.c = str2;
                } else {
                    mgaVar.l = uu6Var;
                }
                mgaVar.e = uu6Var.c;
                mgaVar.f = uu6Var.g;
                mgaVar.k = uu6Var.s;
                CharSequence charSequence2 = uu6Var.I;
                mgaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                mgaVar.i = uu6Var.n;
                mgaVar.j = uu6Var.r;
                mgaVar.h = uu6Var.x;
                TLRPC.BotInlineResult botInlineResult = uu6Var.N;
                if (botInlineResult != null && uu6Var.H) {
                    mgaVar.m = botInlineResult;
                    mgaVar.n = uu6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.Y.f(arrayList2);
    }

    public final void c0(boolean z) {
        if (z == (this.O.getTag() != null)) {
            return;
        }
        this.O.setTag(z ? 1 : null);
        if (this.P.getEditText().isFocused()) {
            bm.w1(this.P.getEditText());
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
        this.O.setTranslationY(z ? 0.0f : bm.M(48.0f));
        this.U.setTranslationY(z ? 0.0f : bm.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = vxb.b5;
        xyb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = vxb.d5;
        xyb.l(aVar2, 5, i2, null);
        xyb.l(this.actionBar, 1, i2, null);
        xyb.l(this.actionBar, 3, vxb.C5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 18));
        s6 x = this.actionBar.x();
        if (this.F) {
            x.a(2, R.drawable.outline_header_search).setContentDescription(fi6.M0(2131745476, null));
        }
        t7 a = x.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(fi6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, fi6.M0(2131747438, null));
        hg8 hg8Var = new hg8(this, context);
        this.S = hg8Var;
        xyb.h(i, null, hg8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(fi6.M0(2131750435, null));
        ag9 ag9Var = new ag9(context, null);
        this.r = ag9Var;
        ag9Var.setPadding(bm.M(6.0f), bm.M(4.0f), bm.M(6.0f), bm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new lb6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, x2f.e(-1, -1, 51));
        ag9 ag9Var2 = this.r;
        t82 t82Var = new t82(this, context, (byte) 9);
        this.s = t82Var;
        ag9Var2.setAdapter(t82Var);
        xyb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        byte b = 8;
        this.x.setVisibility(8);
        this.x.setText(fi6.M0(2131747826, null));
        this.S.addView(this.x, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        byte b2 = 14;
        this.x.setOnTouchListener(new y52((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, x2f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.U.setTranslationY(bm.M(48.0f));
        this.S.addView(this.U, x2f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        xyb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(bm.M(48.0f));
        this.S.addView(this.O, x2f.e(-1, 48, 83));
        this.O.setOnTouchListener(new y52((byte) 15));
        jx3 jx3Var = this.P;
        if (jx3Var != null) {
            jx3Var.q();
        }
        this.P = new jx3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ij7.s1(wkc.t0).H0())});
        this.P.setHint(fi6.M0(2131754447, null));
        vw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        q86 q86Var = new q86((byte) 7, context, this);
        this.Q = q86Var;
        q86Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, x2f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(vxb.f0(bm.M(56.0f), vxb.v0(null, vxb.M5, false), vxb.v0(null, vxb.N5, false)));
        this.R.setImageResource(R.drawable.attach_send);
        this.R.setImportantForAccessibility(2);
        xyb.s(this.R, vxb.O5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new sj(b));
        this.Q.addView(this.R, x2f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new zb7(this, b2));
        this.R.setOnLongClickListener(new yt(this, b));
        float M = bm.M(12.0f);
        TextPaint textPaint = this.V;
        textPaint.setTextSize(M);
        textPaint.setTypeface(bm.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.T = wbVar;
        wbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, x2f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.R9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        jx3 jx3Var = this.P;
        if (jx3Var == null || !jx3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        jx3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ag9 ag9Var = this.r;
        if (ag9Var != null) {
            ag9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        ny4 a = ny4.a();
        ArrayList arrayList2 = a.c;
        ky4 ky4Var = this.f;
        if (!arrayList2.contains(ky4Var)) {
            arrayList2.add(ky4Var);
        }
        jy4 jy4Var = a.d;
        fg8 fg8Var = new fg8(this, 0 == true ? 1 : 0);
        eq eqVar = this.e;
        eqVar.q(jy4Var, fg8Var);
        if (((jy4) eqVar.b) != null) {
            byte b = this.E;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.F) ? (ArrayList) eqVar.e : (ArrayList) eqVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        ov7.f(this.currentAccount).b(this, ov7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        jx3 jx3Var = this.P;
        if (jx3Var != null) {
            jx3Var.q();
        }
        ny4.a().c(this.f);
        ov7.f(this.currentAccount).n(this, ov7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.s;
        if (t82Var != null) {
            t82Var.f();
        }
        jx3 jx3Var = this.P;
        if (jx3Var != null) {
            jx3Var.v();
        }
        ag9 ag9Var = this.r;
        if (ag9Var != null) {
            ag9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
