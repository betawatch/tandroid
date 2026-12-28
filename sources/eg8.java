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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eg8 extends e implements uv7 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final yv1 L;
    public byte M;
    public boolean N;
    public m8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public a8[] Q;
    public FrameLayout R;
    public zx3 S;
    public sx5 T;
    public ImageView U;
    public cg8 V;
    public ub W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public dg8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final qq e;
    public final oz4 f;
    public boolean h;
    public byte n;
    public kf9 r;
    public m82 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public eg8(int i, boolean z, boolean z2, yv1 yv1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new qq((byte) 5);
        this.f = new oz4(new WeakReference(this), new q78((byte) 9));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = yv1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = aje.b5;
        cke.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = aje.d5;
        cke.l(aVar2, 5, i2, null);
        cke.l(this.actionBar, 1, i2, null);
        cke.l(this.actionBar, 3, aje.C5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 20));
        r6 y = this.actionBar.y();
        if (this.I) {
            y.a(2, R.drawable.outline_header_search).setContentDescription(ki6.M0(2131745398, null));
        }
        r7 a = y.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(ki6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, ki6.M0(2131747361, null));
        cg8 cg8Var = new cg8(this, context);
        this.V = cg8Var;
        cke.h(i, null, cg8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(ki6.M0(2131750364, null));
        kf9 kf9Var = new kf9(context, null);
        this.r = kf9Var;
        kf9Var.setPadding(nm.M(6.0f), nm.M(4.0f), nm.M(6.0f), nm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new tb6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, nqh.e(-1, -1, 51));
        kf9 kf9Var2 = this.r;
        m82 m82Var = new m82(this, context, (byte) 14);
        this.s = m82Var;
        kf9Var2.setAdapter(m82Var);
        cke.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        byte b = 17;
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(ki6.M0(2131747749, null));
        this.V.addView(this.x, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new q52((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, nqh.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.X.setTranslationY(nm.M(48.0f));
        this.V.addView(this.X, nqh.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        cke.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(nm.M(48.0f));
        this.V.addView(this.R, nqh.e(-1, 48, 83));
        this.R.setOnTouchListener(new q52((byte) 15));
        zx3 zx3Var = this.S;
        if (zx3Var != null) {
            zx3Var.q();
        }
        this.S = new zx3(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(gj7.w1(b6f.w0).J0())});
        this.S.setHint(ki6.M0(2131754447, null));
        nx3 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        sx5 sx5Var = new sx5((byte) 10, context, this);
        this.T = sx5Var;
        sx5Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, nqh.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(aje.g0(nm.M(56.0f), aje.v0(null, aje.M5, false), aje.v0(null, aje.N5, false)));
        this.U.setImageResource(R.drawable.attach_send);
        this.U.setImportantForAccessibility(2);
        cke.s(this.U, aje.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new hk((byte) 7));
        this.T.addView(this.U, nqh.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new hq6(this, b));
        this.U.setOnLongClickListener(new ku(this, (byte) 9));
        float M = nm.M(12.0f);
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(M);
        textPaint.setTypeface(nm.o());
        ub ubVar = new ub((byte) 26, context, this);
        this.W = ubVar;
        ubVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, nqh.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.H != 0) {
            this.S.setVisibility(8);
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.R9));
        return arrayList;
    }

    public final void h0(lu6 lu6Var) {
        if (lu6Var != null) {
            sh8 sh8Var = new sh8(0, lu6Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            sh8Var.d = text;
            zx3 zx3Var = sh8Var.h0;
            if (zx3Var != null) {
                zx3Var.setText(text);
            }
            sh8Var.w0 = new bf3((Object) this, (byte) 29);
            sh8Var.s0(this.M, this.N);
            presentFragment(sh8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b = this.H;
        boolean z2 = this.K;
        if (!z) {
            sh8 sh8Var2 = new sh8(0, lu6Var, hashMap, arrayList, b, z2, this.L, false);
            Editable text2 = this.S.getText();
            this.a = text2;
            sh8Var2.d = text2;
            zx3 zx3Var2 = sh8Var2.h0;
            if (zx3Var2 != null) {
                zx3Var2.setText(text2);
            }
            sh8Var2.w0 = new bg8(this, hashMap, arrayList, (byte) 0);
            sh8Var2.s0(this.M, this.N);
            presentFragment(sh8Var2);
            return;
        }
        ai8 ai8Var = new ai8(hashMap, arrayList, b, z2, this.L);
        Editable text3 = this.S.getText();
        this.a = text3;
        sh8 sh8Var3 = ai8Var.a;
        if (sh8Var3 != null) {
            sh8Var3.d = text3;
            zx3 zx3Var3 = sh8Var3.h0;
            if (zx3Var3 != null) {
                zx3Var3.setText(text3);
            }
        }
        bg8 bg8Var = new bg8(this, hashMap, arrayList, (byte) 1);
        sh8Var3.w0 = bg8Var;
        sh8 sh8Var4 = ai8Var.b;
        sh8Var4.w0 = bg8Var;
        sh8Var3.x0 = new f98((Object) ai8Var, (byte) 4);
        sh8Var4.x0 = new mk4(ai8Var);
        byte b2 = this.M;
        boolean z3 = this.N;
        sh8Var3.s0(b2, z3);
        sh8Var4.s0(b2, z3);
        presentFragment(ai8Var);
    }

    public final void i0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.b0 == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            ufa ufaVar = new ufa();
            arrayList2.add(ufaVar);
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                String str = uu6Var.h;
                if (str != null) {
                    ufaVar.c = str;
                } else {
                    ufaVar.c = uu6Var.I;
                }
                ufaVar.e = uu6Var.c;
                ufaVar.f = uu6Var.g;
                ufaVar.k = uu6Var.s;
                ufaVar.o = uu6Var.b;
                CharSequence charSequence = uu6Var.a;
                ufaVar.d = charSequence != null ? charSequence.toString() : null;
                ufaVar.i = uu6Var.n;
                ufaVar.j = uu6Var.r;
                ufaVar.h = uu6Var.x;
            } else if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                String str2 = yu6Var.h;
                if (str2 != null) {
                    ufaVar.c = str2;
                } else {
                    ufaVar.l = yu6Var;
                }
                ufaVar.e = yu6Var.c;
                ufaVar.f = yu6Var.g;
                ufaVar.k = yu6Var.s;
                CharSequence charSequence2 = yu6Var.I;
                ufaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                ufaVar.i = yu6Var.n;
                ufaVar.j = yu6Var.r;
                ufaVar.h = yu6Var.x;
                frb frbVar = yu6Var.N;
                if (frbVar != null && yu6Var.H) {
                    ufaVar.m = frbVar;
                    ufaVar.n = yu6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.b0.m(arrayList2);
    }

    public final void j0(boolean z) {
        if (z == (this.R.getTag() != null)) {
            return;
        }
        this.R.setTag(z ? 1 : null);
        if (this.S.getEditText().isFocused()) {
            nm.x1(this.S.getEditText());
        }
        this.S.m(true);
        FrameLayout frameLayout = this.R;
        if (z) {
            frameLayout.setVisibility(0);
            this.T.setVisibility(0);
        } else {
            frameLayout.setVisibility(4);
            this.T.setVisibility(4);
        }
        this.T.setScaleX(z ? 1.0f : 0.2f);
        this.T.setScaleY(z ? 1.0f : 0.2f);
        this.T.setAlpha(z ? 1.0f : 0.0f);
        this.W.setScaleX(z ? 1.0f : 0.2f);
        this.W.setScaleY(z ? 1.0f : 0.2f);
        this.W.setAlpha(z ? 1.0f : 0.0f);
        this.R.setTranslationY(z ? 0.0f : nm.M(48.0f));
        this.X.setTranslationY(z ? 0.0f : nm.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        zx3 zx3Var = this.S;
        if (zx3Var == null || !zx3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        zx3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        kf9 kf9Var = this.r;
        if (kf9Var != null) {
            kf9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        rz4 a = rz4.a();
        ArrayList arrayList2 = a.c;
        oz4 oz4Var = this.f;
        if (!arrayList2.contains(oz4Var)) {
            arrayList2.add(oz4Var);
        }
        nz4 nz4Var = a.d;
        ag8 ag8Var = new ag8(this, 0 == true ? 1 : 0);
        qq qqVar = this.e;
        qqVar.s(nz4Var, ag8Var);
        if (((nz4) qqVar.b) != null) {
            byte b = this.H;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.I) ? (ArrayList) qqVar.e : (ArrayList) qqVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        yv7.f(this.currentAccount).b(this, yv7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        zx3 zx3Var = this.S;
        if (zx3Var != null) {
            zx3Var.q();
        }
        rz4.a().c(this.f);
        yv7.f(this.currentAccount).n(this, yv7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.s;
        if (m82Var != null) {
            m82Var.f();
        }
        zx3 zx3Var = this.S;
        if (zx3Var != null) {
            zx3Var.v();
        }
        kf9 kf9Var = this.r;
        if (kf9Var != null) {
            kf9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 7));
        }
    }
}
