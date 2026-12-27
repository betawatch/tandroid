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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nn8 extends e implements m28 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final qx1 L;
    public byte M;
    public boolean N;
    public o8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public c8[] Q;
    public FrameLayout R;
    public a14 S;
    public ye6 T;
    public ImageView U;
    public ln8 V;
    public wb W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public mn8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final dr e;
    public final o35 f;
    public boolean h;
    public byte n;
    public pn9 r;
    public la2 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public nn8(int i, boolean z, boolean z2, qx1 qx1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new dr((byte) 5);
        this.f = new o35(new WeakReference(this), new le8((byte) 9));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = qx1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = fqd.b5;
        hrd.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = fqd.d5;
        hrd.l(aVar2, 5, i2, null);
        hrd.l(this.actionBar, 1, i2, null);
        hrd.l(this.actionBar, 3, fqd.C5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 18));
        s6 y = this.actionBar.y();
        if (this.I) {
            y.a(2, R.drawable.outline_header_search).setContentDescription(oo6.M0(2131745398, null));
        }
        t7 a = y.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(oo6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, oo6.M0(2131747361, null));
        ln8 ln8Var = new ln8(this, context);
        this.V = ln8Var;
        hrd.h(i, null, ln8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(oo6.M0(2131750364, null));
        pn9 pn9Var = new pn9(context, null);
        this.r = pn9Var;
        pn9Var.setPadding(an.M(6.0f), an.M(4.0f), an.M(6.0f), an.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new vh6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, hyg.e(-1, -1, 51));
        pn9 pn9Var2 = this.r;
        byte b = 9;
        la2 la2Var = new la2(this, context, b);
        this.s = la2Var;
        pn9Var2.setAdapter(la2Var);
        hrd.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        byte b2 = 17;
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(oo6.M0(2131747749, null));
        this.V.addView(this.x, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new p72((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, hyg.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.X.setTranslationY(an.M(48.0f));
        this.V.addView(this.X, hyg.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        hrd.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(an.M(48.0f));
        this.V.addView(this.R, hyg.e(-1, 48, 83));
        this.R.setOnTouchListener(new p72((byte) 15));
        a14 a14Var = this.S;
        if (a14Var != null) {
            a14Var.q();
        }
        this.S = new a14(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(wp7.w1(aee.w0).J0())});
        this.S.setHint(oo6.M0(2131754447, null));
        n04 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        ye6 ye6Var = new ye6((byte) 7, context, this);
        this.T = ye6Var;
        ye6Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, hyg.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(fqd.g0(an.M(56.0f), fqd.v0(null, fqd.M5, false), fqd.v0(null, fqd.N5, false)));
        this.U.setImageResource(R.drawable.attach_send);
        this.U.setImportantForAccessibility(2);
        hrd.s(this.U, fqd.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new sk((byte) 6));
        this.T.addView(this.U, hyg.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new nw6(this, b2));
        this.U.setOnLongClickListener(new yu(this, b));
        float M = an.M(12.0f);
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(M);
        textPaint.setTypeface(an.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.W = wbVar;
        wbVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, hyg.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.R9));
        return arrayList;
    }

    public final void h0(v07 v07Var) {
        if (v07Var != null) {
            bp8 bp8Var = new bp8(0, v07Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            bp8Var.d = text;
            a14 a14Var = bp8Var.h0;
            if (a14Var != null) {
                a14Var.setText(text);
            }
            bp8Var.w0 = new jc5(this, (byte) 17);
            bp8Var.s0(this.M, this.N);
            presentFragment(bp8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b = this.H;
        boolean z2 = this.K;
        if (!z) {
            bp8 bp8Var2 = new bp8(0, v07Var, hashMap, arrayList, b, z2, this.L, false);
            Editable text2 = this.S.getText();
            this.a = text2;
            bp8Var2.d = text2;
            a14 a14Var2 = bp8Var2.h0;
            if (a14Var2 != null) {
                a14Var2.setText(text2);
            }
            bp8Var2.w0 = new kn8(this, hashMap, arrayList, (byte) 0);
            bp8Var2.s0(this.M, this.N);
            presentFragment(bp8Var2);
            return;
        }
        jp8 jp8Var = new jp8(hashMap, arrayList, b, z2, this.L);
        Editable text3 = this.S.getText();
        this.a = text3;
        bp8 bp8Var3 = jp8Var.a;
        if (bp8Var3 != null) {
            bp8Var3.d = text3;
            a14 a14Var3 = bp8Var3.h0;
            if (a14Var3 != null) {
                a14Var3.setText(text3);
            }
        }
        kn8 kn8Var = new kn8(this, hashMap, arrayList, (byte) 1);
        bp8Var3.w0 = kn8Var;
        bp8 bp8Var4 = jp8Var.b;
        bp8Var4.w0 = kn8Var;
        bp8Var3.x0 = new zk8(jp8Var, (byte) 2);
        bp8Var4.x0 = new al3((Object) jp8Var, (byte) 29);
        byte b2 = this.M;
        boolean z3 = this.N;
        bp8Var3.s0(b2, z3);
        bp8Var4.s0(b2, z3);
        presentFragment(jp8Var);
    }

    public final void i0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.b0 == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            woa woaVar = new woa();
            arrayList2.add(woaVar);
            if (obj instanceof f17) {
                f17 f17Var = (f17) obj;
                String str = f17Var.h;
                if (str != null) {
                    woaVar.c = str;
                } else {
                    woaVar.c = f17Var.I;
                }
                woaVar.e = f17Var.c;
                woaVar.f = f17Var.g;
                woaVar.k = f17Var.s;
                woaVar.o = f17Var.b;
                CharSequence charSequence = f17Var.a;
                woaVar.d = charSequence != null ? charSequence.toString() : null;
                woaVar.i = f17Var.n;
                woaVar.j = f17Var.r;
                woaVar.h = f17Var.x;
            } else if (obj instanceof j17) {
                j17 j17Var = (j17) obj;
                String str2 = j17Var.h;
                if (str2 != null) {
                    woaVar.c = str2;
                } else {
                    woaVar.l = j17Var;
                }
                woaVar.e = j17Var.c;
                woaVar.f = j17Var.g;
                woaVar.k = j17Var.s;
                CharSequence charSequence2 = j17Var.I;
                woaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                woaVar.i = j17Var.n;
                woaVar.j = j17Var.r;
                woaVar.h = j17Var.x;
                TLRPC.BotInlineResult botInlineResult = j17Var.N;
                if (botInlineResult != null && j17Var.H) {
                    woaVar.m = botInlineResult;
                    woaVar.n = j17Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.b0.h(arrayList2);
    }

    public final void j0(boolean z) {
        if (z == (this.R.getTag() != null)) {
            return;
        }
        this.R.setTag(z ? 1 : null);
        if (this.S.getEditText().isFocused()) {
            an.x1(this.S.getEditText());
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
        this.R.setTranslationY(z ? 0.0f : an.M(48.0f));
        this.X.setTranslationY(z ? 0.0f : an.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        a14 a14Var = this.S;
        if (a14Var == null || !a14Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        a14Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        pn9 pn9Var = this.r;
        if (pn9Var != null) {
            pn9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        r35 a = r35.a();
        ArrayList arrayList2 = a.c;
        o35 o35Var = this.f;
        if (!arrayList2.contains(o35Var)) {
            arrayList2.add(o35Var);
        }
        n35 n35Var = a.d;
        jn8 jn8Var = new jn8(this, 0 == true ? 1 : 0);
        dr drVar = this.e;
        drVar.q(n35Var, jn8Var);
        if (((n35) drVar.b) != null) {
            byte b = this.H;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.I) ? (ArrayList) drVar.e : (ArrayList) drVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        q28.f(this.currentAccount).b(this, q28.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        a14 a14Var = this.S;
        if (a14Var != null) {
            a14Var.q();
        }
        r35.a().c(this.f);
        q28.f(this.currentAccount).n(this, q28.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        la2 la2Var = this.s;
        if (la2Var != null) {
            la2Var.f();
        }
        a14 a14Var = this.S;
        if (a14Var != null) {
            a14Var.v();
        }
        pn9 pn9Var = this.r;
        if (pn9Var != null) {
            pn9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
