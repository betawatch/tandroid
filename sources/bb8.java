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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bb8 extends e implements hq7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final cv1 I;
    public byte J;
    public boolean K;
    public m8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public a8[] N;
    public FrameLayout O;
    public vu3 P;
    public i46 Q;
    public ImageView R;
    public za8 S;
    public tb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public ab8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final ep e;
    public final ov4 f;
    public boolean h;
    public byte n;
    public ra9 r;
    public s20 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public bb8(int i, boolean z, boolean z2, cv1 cv1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new ep((byte) 4);
        this.f = new ov4(new WeakReference(this), new xr7((byte) 29));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = cv1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void Y(kq6 kq6Var) {
        if (kq6Var != null) {
            qc8 qc8Var = new qc8(0, kq6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            qc8Var.d = text;
            vu3 vu3Var = qc8Var.e0;
            if (vu3Var != null) {
                vu3Var.setText(text);
            }
            qc8Var.t0 = new h44((Object) this, (byte) 23);
            qc8Var.j0(this.J, this.K);
            presentFragment(qc8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (!z) {
            qc8 qc8Var2 = new qc8(0, kq6Var, hashMap, arrayList, b, z2, this.I, false);
            Editable text2 = this.P.getText();
            this.a = text2;
            qc8Var2.d = text2;
            vu3 vu3Var2 = qc8Var2.e0;
            if (vu3Var2 != null) {
                vu3Var2.setText(text2);
            }
            qc8Var2.t0 = new ya8(this, hashMap, arrayList, (byte) 0);
            qc8Var2.j0(this.J, this.K);
            presentFragment(qc8Var2);
            return;
        }
        yc8 yc8Var = new yc8(hashMap, arrayList, b, z2, this.I);
        Editable text3 = this.P.getText();
        this.a = text3;
        qc8 qc8Var3 = yc8Var.a;
        if (qc8Var3 != null) {
            qc8Var3.d = text3;
            vu3 vu3Var3 = qc8Var3.e0;
            if (vu3Var3 != null) {
                vu3Var3.setText(text3);
            }
        }
        ya8 ya8Var = new ya8(this, hashMap, arrayList, (byte) 1);
        qc8Var3.t0 = ya8Var;
        qc8 qc8Var4 = yc8Var.b;
        qc8Var4.t0 = ya8Var;
        qc8Var3.u0 = new zh4((Object) yc8Var, (byte) 24);
        qc8Var4.u0 = new bj4((Object) yc8Var, (byte) 26);
        byte b2 = this.J;
        boolean z3 = this.K;
        qc8Var3.j0(b2, z3);
        qc8Var4.j0(b2, z3);
        presentFragment(yc8Var);
    }

    public final void Z(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.Y == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            jba jbaVar = new jba();
            arrayList2.add(jbaVar);
            if (obj instanceof uq6) {
                uq6 uq6Var = (uq6) obj;
                String str = uq6Var.h;
                if (str != null) {
                    jbaVar.c = str;
                } else {
                    jbaVar.c = uq6Var.I;
                }
                jbaVar.e = uq6Var.c;
                jbaVar.f = uq6Var.g;
                jbaVar.k = uq6Var.s;
                jbaVar.o = uq6Var.b;
                CharSequence charSequence = uq6Var.a;
                jbaVar.d = charSequence != null ? charSequence.toString() : null;
                jbaVar.i = uq6Var.n;
                jbaVar.j = uq6Var.r;
                jbaVar.h = uq6Var.x;
            } else if (obj instanceof yq6) {
                yq6 yq6Var = (yq6) obj;
                String str2 = yq6Var.h;
                if (str2 != null) {
                    jbaVar.c = str2;
                } else {
                    jbaVar.l = yq6Var;
                }
                jbaVar.e = yq6Var.c;
                jbaVar.f = yq6Var.g;
                jbaVar.k = yq6Var.s;
                CharSequence charSequence2 = yq6Var.I;
                jbaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                jbaVar.i = yq6Var.n;
                jbaVar.j = yq6Var.r;
                jbaVar.h = yq6Var.x;
                TLRPC.BotInlineResult botInlineResult = yq6Var.N;
                if (botInlineResult != null && yq6Var.H) {
                    jbaVar.m = botInlineResult;
                    jbaVar.n = yq6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.Y.m(arrayList2);
    }

    public final void a0(boolean z) {
        if (z == (this.O.getTag() != null)) {
            return;
        }
        this.O.setTag(z ? 1 : null);
        if (this.P.getEditText().isFocused()) {
            hl.u1(this.P.getEditText());
        }
        this.P.k(true);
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
        this.O.setTranslationY(z ? 0.0f : hl.M(48.0f));
        this.U.setTranslationY(z ? 0.0f : hl.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.da));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = xrb.h5;
        vsb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = xrb.j5;
        vsb.l(aVar2, 5, i2, null);
        vsb.l(this.actionBar, 1, i2, null);
        vsb.l(this.actionBar, 3, xrb.I5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 19));
        r6 t = this.actionBar.t();
        if (this.F) {
            t.a(2, R.drawable.outline_header_search).setContentDescription(xd6.M0(2131745556, null));
        }
        r7 a = t.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(xd6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, xd6.M0(2131747515, null));
        za8 za8Var = new za8(this, context);
        this.S = za8Var;
        vsb.h(i, null, za8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(xd6.M0(2131750437, null));
        ra9 ra9Var = new ra9(context, null);
        this.r = ra9Var;
        ra9Var.setPadding(hl.M(6.0f), hl.M(4.0f), hl.M(6.0f), hl.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new e76(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, rwe.e(-1, -1, 51));
        ra9 ra9Var2 = this.r;
        byte b = 10;
        s20 s20Var = new s20(this, context, b);
        this.s = s20Var;
        ra9Var2.setAdapter(s20Var);
        vsb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        byte b2 = 8;
        this.x.setVisibility(8);
        this.x.setText(xd6.M0(2131747903, null));
        this.S.addView(this.x, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new e02((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, rwe.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.U.setTranslationY(hl.M(48.0f));
        this.S.addView(this.U, rwe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        vsb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(hl.M(48.0f));
        this.S.addView(this.O, rwe.e(-1, 48, 83));
        this.O.setOnTouchListener(new e02((byte) 19));
        vu3 vu3Var = this.P;
        if (vu3Var != null) {
            vu3Var.o();
        }
        this.P = new vu3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ef7.s1(wec.t0).H0())});
        this.P.setHint(xd6.M0(2131754447, null));
        lu3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        i46 i46Var = new i46((byte) 7, context, this);
        this.Q = i46Var;
        i46Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, rwe.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(xrb.h0(hl.M(56.0f), xrb.w0(null, xrb.S5, false), xrb.w0(null, xrb.T5, false)));
        this.R.setImageResource(R.drawable.attach_send);
        this.R.setImportantForAccessibility(2);
        vsb.s(this.R, xrb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new yi(b2));
        this.Q.addView(this.R, rwe.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new tt7(this, b));
        this.R.setOnLongClickListener(new ys(this, b2));
        float M = hl.M(12.0f);
        TextPaint textPaint = this.V;
        textPaint.setTextSize(M);
        textPaint.setTypeface(hl.o());
        tb tbVar = new tb((byte) 25, context, this);
        this.T = tbVar;
        tbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, rwe.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.X9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        vu3 vu3Var = this.P;
        if (vu3Var == null || !vu3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        vu3Var.k(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ra9 ra9Var = this.r;
        if (ra9Var != null) {
            ra9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        rv4 a = rv4.a();
        ArrayList arrayList2 = a.c;
        ov4 ov4Var = this.f;
        if (!arrayList2.contains(ov4Var)) {
            arrayList2.add(ov4Var);
        }
        nv4 nv4Var = a.d;
        xa8 xa8Var = new xa8(this, 0 == true ? 1 : 0);
        ep epVar = this.e;
        epVar.q(nv4Var, xa8Var);
        if (((nv4) epVar.b) != null) {
            byte b = this.E;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.F) ? (ArrayList) epVar.e : (ArrayList) epVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        lq7.f(this.currentAccount).b(this, lq7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        vu3 vu3Var = this.P;
        if (vu3Var != null) {
            vu3Var.o();
        }
        rv4.a().c(this.f);
        lq7.f(this.currentAccount).n(this, lq7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.s;
        if (s20Var != null) {
            s20Var.f();
        }
        vu3 vu3Var = this.P;
        if (vu3Var != null) {
            vu3Var.s();
        }
        ra9 ra9Var = this.r;
        if (ra9Var != null) {
            ra9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }
}
