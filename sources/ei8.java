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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ei8 extends e implements tw7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final zv1 I;
    public byte J;
    public boolean K;
    public o8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public c8[] N;
    public FrameLayout O;
    public nx3 P;
    public bm6 Q;
    public ImageView R;
    public ci8 S;
    public wb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public di8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final eq e;
    public final ty4 f;
    public boolean h;
    public byte n;
    public bi9 r;
    public o82 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public ei8(int i, boolean z, boolean z2, zv1 zv1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new eq((byte) 5);
        this.f = new ty4(new WeakReference(this), new ze8((byte) 4));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = zv1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void Z(mv6 mv6Var) {
        if (mv6Var != null) {
            rj8 rj8Var = new rj8(0, mv6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            rj8Var.d = text;
            nx3 nx3Var = rj8Var.e0;
            if (nx3Var != null) {
                nx3Var.setText(text);
            }
            rj8Var.t0 = new en4((Object) this, (byte) 20);
            rj8Var.k0(this.J, this.K);
            presentFragment(rj8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (!z) {
            rj8 rj8Var2 = new rj8(0, mv6Var, hashMap, arrayList, b, z2, this.I, false);
            Editable text2 = this.P.getText();
            this.a = text2;
            rj8Var2.d = text2;
            nx3 nx3Var2 = rj8Var2.e0;
            if (nx3Var2 != null) {
                nx3Var2.setText(text2);
            }
            rj8Var2.t0 = new bi8(this, hashMap, arrayList, (byte) 0);
            rj8Var2.k0(this.J, this.K);
            presentFragment(rj8Var2);
            return;
        }
        zj8 zj8Var = new zj8(hashMap, arrayList, b, z2, this.I);
        Editable text3 = this.P.getText();
        this.a = text3;
        rj8 rj8Var3 = zj8Var.a;
        if (rj8Var3 != null) {
            rj8Var3.d = text3;
            nx3 nx3Var3 = rj8Var3.e0;
            if (nx3Var3 != null) {
                nx3Var3.setText(text3);
            }
        }
        bi8 bi8Var = new bi8(this, hashMap, arrayList, (byte) 1);
        rj8Var3.t0 = bi8Var;
        rj8 rj8Var4 = zj8Var.b;
        rj8Var4.t0 = bi8Var;
        rj8Var3.u0 = new pr4((Object) zj8Var, (byte) 25);
        rj8Var4.u0 = new gm3((Object) zj8Var, (byte) 29);
        byte b2 = this.J;
        boolean z3 = this.K;
        rj8Var3.k0(b2, z3);
        rj8Var4.k0(b2, z3);
        presentFragment(zj8Var);
    }

    public final void a0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.Y == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            oia oiaVar = new oia();
            arrayList2.add(oiaVar);
            if (obj instanceof xv6) {
                xv6 xv6Var = (xv6) obj;
                String str = xv6Var.h;
                if (str != null) {
                    oiaVar.c = str;
                } else {
                    oiaVar.c = xv6Var.I;
                }
                oiaVar.e = xv6Var.c;
                oiaVar.f = xv6Var.g;
                oiaVar.k = xv6Var.s;
                oiaVar.o = xv6Var.b;
                CharSequence charSequence = xv6Var.a;
                oiaVar.d = charSequence != null ? charSequence.toString() : null;
                oiaVar.i = xv6Var.n;
                oiaVar.j = xv6Var.r;
                oiaVar.h = xv6Var.x;
            } else if (obj instanceof bw6) {
                bw6 bw6Var = (bw6) obj;
                String str2 = bw6Var.h;
                if (str2 != null) {
                    oiaVar.c = str2;
                } else {
                    oiaVar.l = bw6Var;
                }
                oiaVar.e = bw6Var.c;
                oiaVar.f = bw6Var.g;
                oiaVar.k = bw6Var.s;
                CharSequence charSequence2 = bw6Var.I;
                oiaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                oiaVar.i = bw6Var.n;
                oiaVar.j = bw6Var.r;
                oiaVar.h = bw6Var.x;
                TLRPC.BotInlineResult botInlineResult = bw6Var.N;
                if (botInlineResult != null && bw6Var.H) {
                    oiaVar.m = botInlineResult;
                    oiaVar.n = bw6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.Y.j(arrayList2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.X9));
    }

    public final void b0(boolean z) {
        if (z == (this.O.getTag() != null)) {
            return;
        }
        this.O.setTag(z ? 1 : null);
        if (this.P.getEditText().isFocused()) {
            bm.x1(this.P.getEditText());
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
        int i = p0c.b5;
        r1c.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = p0c.d5;
        r1c.l(aVar2, 5, i2, null);
        r1c.l(this.actionBar, 1, i2, null);
        r1c.l(this.actionBar, 3, p0c.C5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 19));
        s6 w = this.actionBar.w();
        if (this.F) {
            w.a(2, R.drawable.outline_header_search).setContentDescription(wi6.M0(2131745426, null));
        }
        t7 a = w.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(wi6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, wi6.M0(2131747389, null));
        ci8 ci8Var = new ci8(this, context);
        this.S = ci8Var;
        r1c.h(i, null, ci8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(wi6.M0(2131750398, null));
        bi9 bi9Var = new bi9(context, null);
        this.r = bi9Var;
        bi9Var.setPadding(bm.M(6.0f), bm.M(4.0f), bm.M(6.0f), bm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new cc6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, o6f.e(-1, -1, 51));
        bi9 bi9Var2 = this.r;
        o82 o82Var = new o82(this, context, (byte) 9);
        this.s = o82Var;
        bi9Var2.setAdapter(o82Var);
        r1c.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        byte b = 8;
        this.x.setVisibility(8);
        this.x.setText(wi6.M0(2131747777, null));
        this.S.addView(this.x, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new s52((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, o6f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.U.setTranslationY(bm.M(48.0f));
        this.S.addView(this.U, o6f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        r1c.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(bm.M(48.0f));
        this.S.addView(this.O, o6f.e(-1, 48, 83));
        byte b2 = 15;
        this.O.setOnTouchListener(new s52((byte) 15));
        nx3 nx3Var = this.P;
        if (nx3Var != null) {
            nx3Var.q();
        }
        this.P = new nx3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(pk7.u1(znc.t0).H0())});
        this.P.setHint(wi6.M0(2131754447, null));
        zw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        bm6 bm6Var = new bm6((byte) 6, context, this);
        this.Q = bm6Var;
        bm6Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, o6f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(p0c.g0(bm.M(56.0f), p0c.v0(null, p0c.M5, false), p0c.v0(null, p0c.N5, false)));
        this.R.setImageResource(R.drawable.attach_send);
        this.R.setImportantForAccessibility(2);
        r1c.s(this.R, p0c.O5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new sj(b));
        this.Q.addView(this.R, o6f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new v17(this, b2));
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
        this.S.addView(this.T, o6f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.R9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nx3 nx3Var = this.P;
        if (nx3Var == null || !nx3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        nx3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bi9 bi9Var = this.r;
        if (bi9Var != null) {
            bi9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        wy4 a = wy4.a();
        ArrayList arrayList2 = a.c;
        ty4 ty4Var = this.f;
        if (!arrayList2.contains(ty4Var)) {
            arrayList2.add(ty4Var);
        }
        sy4 sy4Var = a.d;
        ai8 ai8Var = new ai8(this, 0 == true ? 1 : 0);
        eq eqVar = this.e;
        eqVar.q(sy4Var, ai8Var);
        if (((sy4) eqVar.b) != null) {
            byte b = this.E;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.F) ? (ArrayList) eqVar.e : (ArrayList) eqVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        xw7.f(this.currentAccount).b(this, xw7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        nx3 nx3Var = this.P;
        if (nx3Var != null) {
            nx3Var.q();
        }
        wy4.a().c(this.f);
        xw7.f(this.currentAccount).n(this, xw7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        o82 o82Var = this.s;
        if (o82Var != null) {
            o82Var.f();
        }
        nx3 nx3Var = this.P;
        if (nx3Var != null) {
            nx3Var.v();
        }
        bi9 bi9Var = this.r;
        if (bi9Var != null) {
            bi9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
