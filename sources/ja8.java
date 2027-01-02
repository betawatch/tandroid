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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ja8 extends e implements fq7 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final ku1 L;
    public byte M;
    public boolean N;
    public o8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public c8[] Q;
    public FrameLayout R;
    public zu3 S;
    public ks5 T;
    public ImageView U;
    public ha8 V;
    public wb W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public ia8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final sq e;
    public final fv4 f;
    public boolean h;
    public byte n;
    public a89 r;
    public st s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public ja8(int i, boolean z, boolean z2, ku1 ku1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new sq((byte) 6);
        this.f = new fv4(new WeakReference(this), new r28((byte) 8));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = ku1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = eve.b5;
        fwe.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = eve.d5;
        fwe.l(aVar2, 5, i2, null);
        fwe.l(this.actionBar, 1, i2, null);
        fwe.l(this.actionBar, 3, eve.C5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 24));
        t6 y = this.actionBar.y();
        if (this.I) {
            y.a(2, R.drawable.outline_header_search).setContentDescription(md6.M0(2131745365, null));
        }
        t7 a = y.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(md6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, md6.M0(2131747328, null));
        ha8 ha8Var = new ha8(this, context);
        this.V = ha8Var;
        fwe.h(i, null, ha8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(md6.M0(2131750364, null));
        a89 a89Var = new a89(context, null);
        this.r = a89Var;
        a89Var.setPadding(pm.M(6.0f), pm.M(4.0f), pm.M(6.0f), pm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new h66(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, f2i.e(-1, -1, 51));
        a89 a89Var2 = this.r;
        st stVar = new st((byte) 18, context, (Object) this);
        this.s = stVar;
        a89Var2.setAdapter(stVar);
        fwe.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        byte b = 17;
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(md6.M0(2131747716, null));
        this.V.addView(this.x, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new a42((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, f2i.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.X.setTranslationY(pm.M(48.0f));
        this.V.addView(this.X, f2i.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        fwe.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(pm.M(48.0f));
        this.V.addView(this.R, f2i.e(-1, 48, 83));
        this.R.setOnTouchListener(new a42((byte) 15));
        zu3 zu3Var = this.S;
        if (zu3Var != null) {
            zu3Var.q();
        }
        this.S = new zu3(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(rd7.w1(yhf.w0).J0())});
        this.S.setHint(md6.M0(2131754447, null));
        ou3 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        ks5 ks5Var = new ks5((byte) 10, context, this);
        this.T = ks5Var;
        ks5Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, f2i.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(eve.g0(pm.M(56.0f), eve.v0(null, eve.M5, false), eve.v0(null, eve.N5, false)));
        this.U.setImageResource(R.drawable.attach_send);
        this.U.setImportantForAccessibility(2);
        fwe.s(this.U, eve.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new jk((byte) 7));
        this.T.addView(this.U, f2i.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new gl6(this, b));
        this.U.setOnLongClickListener(new lu(this, (byte) 9));
        float M = pm.M(12.0f);
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(M);
        textPaint.setTypeface(pm.o());
        wb wbVar = new wb((byte) 27, context, this);
        this.W = wbVar;
        wbVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, f2i.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.s) {
            removeSelfFromStack(true);
        }
    }

    public final void e0(mp6 mp6Var) {
        if (mp6Var != null) {
            wb8 wb8Var = new wb8(0, mp6Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            wb8Var.d = text;
            zu3 zu3Var = wb8Var.h0;
            if (zu3Var != null) {
                zu3Var.setText(text);
            }
            wb8Var.w0 = new kg4(this);
            wb8Var.s0(this.M, this.N);
            presentFragment(wb8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b = this.H;
        boolean z2 = this.K;
        if (!z) {
            wb8 wb8Var2 = new wb8(0, mp6Var, hashMap, arrayList, b, z2, this.L, false);
            Editable text2 = this.S.getText();
            this.a = text2;
            wb8Var2.d = text2;
            zu3 zu3Var2 = wb8Var2.h0;
            if (zu3Var2 != null) {
                zu3Var2.setText(text2);
            }
            wb8Var2.w0 = new ga8(this, hashMap, arrayList, (byte) 0);
            wb8Var2.s0(this.M, this.N);
            presentFragment(wb8Var2);
            return;
        }
        ec8 ec8Var = new ec8(hashMap, arrayList, b, z2, this.L);
        Editable text3 = this.S.getText();
        this.a = text3;
        wb8 wb8Var3 = ec8Var.a;
        if (wb8Var3 != null) {
            wb8Var3.d = text3;
            zu3 zu3Var3 = wb8Var3.h0;
            if (zu3Var3 != null) {
                zu3Var3.setText(text3);
            }
        }
        ga8 ga8Var = new ga8(this, hashMap, arrayList, (byte) 1);
        wb8Var3.w0 = ga8Var;
        wb8 wb8Var4 = ec8Var.b;
        wb8Var4.w0 = ga8Var;
        wb8Var3.x0 = new mq6((Object) ec8Var, (byte) 9);
        wb8Var4.x0 = new i88(ec8Var, (byte) 3);
        byte b2 = this.M;
        boolean z3 = this.N;
        wb8Var3.s0(b2, z3);
        wb8Var4.s0(b2, z3);
        presentFragment(ec8Var);
    }

    public final void g0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.b0 == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            t6a t6aVar = new t6a();
            arrayList2.add(t6aVar);
            if (obj instanceof vp6) {
                vp6 vp6Var = (vp6) obj;
                String str = vp6Var.h;
                if (str != null) {
                    t6aVar.c = str;
                } else {
                    t6aVar.c = vp6Var.I;
                }
                t6aVar.e = vp6Var.c;
                t6aVar.f = vp6Var.g;
                t6aVar.k = vp6Var.s;
                t6aVar.o = vp6Var.b;
                CharSequence charSequence = vp6Var.a;
                t6aVar.d = charSequence != null ? charSequence.toString() : null;
                t6aVar.i = vp6Var.n;
                t6aVar.j = vp6Var.r;
                t6aVar.h = vp6Var.x;
            } else if (obj instanceof zp6) {
                zp6 zp6Var = (zp6) obj;
                String str2 = zp6Var.h;
                if (str2 != null) {
                    t6aVar.c = str2;
                } else {
                    t6aVar.l = zp6Var;
                }
                t6aVar.e = zp6Var.c;
                t6aVar.f = zp6Var.g;
                t6aVar.k = zp6Var.s;
                CharSequence charSequence2 = zp6Var.I;
                t6aVar.d = charSequence2 != null ? charSequence2.toString() : null;
                t6aVar.i = zp6Var.n;
                t6aVar.j = zp6Var.r;
                t6aVar.h = zp6Var.x;
                ghb ghbVar = zp6Var.N;
                if (ghbVar != null && zp6Var.H) {
                    t6aVar.m = ghbVar;
                    t6aVar.n = zp6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.b0.h(arrayList2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.R9));
        return arrayList;
    }

    public final void h0(boolean z) {
        if (z == (this.R.getTag() != null)) {
            return;
        }
        this.R.setTag(z ? 1 : null);
        if (this.S.getEditText().isFocused()) {
            pm.x1(this.S.getEditText());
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
        this.R.setTranslationY(z ? 0.0f : pm.M(48.0f));
        this.X.setTranslationY(z ? 0.0f : pm.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        zu3 zu3Var = this.S;
        if (zu3Var == null || !zu3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        zu3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a89 a89Var = this.r;
        if (a89Var != null) {
            a89Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        iv4 a = iv4.a();
        ArrayList arrayList2 = a.c;
        fv4 fv4Var = this.f;
        if (!arrayList2.contains(fv4Var)) {
            arrayList2.add(fv4Var);
        }
        ev4 ev4Var = a.d;
        fa8 fa8Var = new fa8(this, 0 == true ? 1 : 0);
        sq sqVar = this.e;
        sqVar.t(ev4Var, fa8Var);
        if (((ev4) sqVar.b) != null) {
            byte b = this.H;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.I) ? (ArrayList) sqVar.e : (ArrayList) sqVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        jq7.f(this.currentAccount).b(this, jq7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        zu3 zu3Var = this.S;
        if (zu3Var != null) {
            zu3Var.q();
        }
        iv4.a().c(this.f);
        jq7.f(this.currentAccount).n(this, jq7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.s;
        if (stVar != null) {
            stVar.f();
        }
        zu3 zu3Var = this.S;
        if (zu3Var != null) {
            zu3Var.v();
        }
        a89 a89Var = this.r;
        if (a89Var != null) {
            a89Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
