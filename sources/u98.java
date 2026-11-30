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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u98 extends e implements ap7 {
    public final boolean E;
    public final boolean F;
    public final cv1 G;
    public byte H;
    public boolean I;
    public m8 J;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public a8[] L;
    public FrameLayout M;
    public su3 N;
    public f36 O;
    public ImageView P;
    public s98 Q;
    public sb R;
    public View S;
    public final TextPaint T;
    public final RectF U;
    public final Paint V;
    public t98 W;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public boolean e;
    public byte f;
    public l99 h;
    public s20 n;
    public FrameLayout r;
    public TextView s;
    public boolean w;
    public final byte x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public u98(int i, boolean z, boolean z2, cv1 cv1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = false;
        this.f = (byte) 2;
        this.y = true;
        this.I = true;
        this.T = new TextPaint(1);
        this.U = new RectF();
        this.V = new Paint(1);
        this.G = cv1Var;
        this.x = i;
        this.E = z;
        this.F = z2;
    }

    public final void X(hp6 hp6Var) {
        if (hp6Var != null) {
            jb8 jb8Var = new jb8(0, hp6Var, this.b, this.c, this.x, this.F, this.G, false);
            Editable text = this.N.getText();
            this.a = text;
            jb8Var.d = text;
            su3 su3Var = jb8Var.e0;
            if (su3Var != null) {
                su3Var.setText(text);
            }
            jb8Var.t0 = new jj3((Object) this, (byte) 25);
            jb8Var.i0(this.H, this.I);
            presentFragment(jb8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.E;
        byte b = this.x;
        boolean z2 = this.F;
        if (!z) {
            jb8 jb8Var2 = new jb8(0, hp6Var, hashMap, arrayList, b, z2, this.G, false);
            Editable text2 = this.N.getText();
            this.a = text2;
            jb8Var2.d = text2;
            su3 su3Var2 = jb8Var2.e0;
            if (su3Var2 != null) {
                su3Var2.setText(text2);
            }
            jb8Var2.t0 = new r98(this, hashMap, arrayList, (byte) 0);
            jb8Var2.i0(this.H, this.I);
            presentFragment(jb8Var2);
            return;
        }
        rb8 rb8Var = new rb8(hashMap, arrayList, b, z2, this.G);
        Editable text3 = this.N.getText();
        this.a = text3;
        jb8 jb8Var3 = rb8Var.a;
        if (jb8Var3 != null) {
            jb8Var3.d = text3;
            su3 su3Var3 = jb8Var3.e0;
            if (su3Var3 != null) {
                su3Var3.setText(text3);
            }
        }
        r98 r98Var = new r98(this, hashMap, arrayList, (byte) 1);
        jb8Var3.t0 = r98Var;
        jb8 jb8Var4 = rb8Var.b;
        jb8Var4.t0 = r98Var;
        jb8Var3.u0 = new e44(rb8Var, (byte) 23);
        jb8Var4.u0 = new hk4((Object) rb8Var, (byte) 26);
        byte b2 = this.H;
        boolean z3 = this.I;
        jb8Var3.i0(b2, z3);
        jb8Var4.i0(b2, z3);
        presentFragment(rb8Var);
    }

    public final void Y(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.W == null || this.w) {
            return;
        }
        this.w = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            daa daaVar = new daa();
            arrayList2.add(daaVar);
            if (obj instanceof rp6) {
                rp6 rp6Var = (rp6) obj;
                String str = rp6Var.h;
                if (str != null) {
                    daaVar.c = str;
                } else {
                    daaVar.c = rp6Var.I;
                }
                daaVar.e = rp6Var.c;
                daaVar.f = rp6Var.g;
                daaVar.k = rp6Var.s;
                daaVar.o = rp6Var.b;
                CharSequence charSequence = rp6Var.a;
                daaVar.d = charSequence != null ? charSequence.toString() : null;
                daaVar.i = rp6Var.n;
                daaVar.j = rp6Var.r;
                daaVar.h = rp6Var.x;
            } else if (obj instanceof vp6) {
                vp6 vp6Var = (vp6) obj;
                String str2 = vp6Var.h;
                if (str2 != null) {
                    daaVar.c = str2;
                } else {
                    daaVar.l = vp6Var;
                }
                daaVar.e = vp6Var.c;
                daaVar.f = vp6Var.g;
                daaVar.k = vp6Var.s;
                CharSequence charSequence2 = vp6Var.I;
                daaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                daaVar.i = vp6Var.n;
                daaVar.j = vp6Var.r;
                daaVar.h = vp6Var.x;
                TLRPC.BotInlineResult botInlineResult = vp6Var.N;
                if (botInlineResult != null && vp6Var.H) {
                    daaVar.m = botInlineResult;
                    daaVar.n = vp6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.W.m(arrayList2);
    }

    public final void Z(boolean z) {
        if (z == (this.M.getTag() != null)) {
            return;
        }
        this.M.setTag(z ? 1 : null);
        if (this.N.getEditText().isFocused()) {
            gl.u1(this.N.getEditText());
        }
        this.N.k(true);
        FrameLayout frameLayout = this.M;
        if (z) {
            frameLayout.setVisibility(0);
            this.O.setVisibility(0);
        } else {
            frameLayout.setVisibility(4);
            this.O.setVisibility(4);
        }
        this.O.setScaleX(z ? 1.0f : 0.2f);
        this.O.setScaleY(z ? 1.0f : 0.2f);
        this.O.setAlpha(z ? 1.0f : 0.0f);
        this.R.setScaleX(z ? 1.0f : 0.2f);
        this.R.setScaleY(z ? 1.0f : 0.2f);
        this.R.setAlpha(z ? 1.0f : 0.0f);
        this.M.setTranslationY(z ? 0.0f : gl.M(48.0f));
        this.S.setTranslationY(z ? 0.0f : gl.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.da));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = pqb.h5;
        nrb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = pqb.j5;
        nrb.l(aVar2, 5, i2, null);
        nrb.l(this.actionBar, 1, i2, null);
        nrb.l(this.actionBar, 3, pqb.I5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 19));
        r6 u = this.actionBar.u();
        if (this.y) {
            u.a(2, R.drawable.outline_header_search).setContentDescription(sc6.M0(2131745556, null));
        }
        r7 a = u.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(sc6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, sc6.M0(2131747515, null));
        s98 s98Var = new s98(this, context);
        this.Q = s98Var;
        nrb.h(i, null, s98Var);
        this.fragmentView = this.Q;
        this.actionBar.setTitle(sc6.M0(2131750437, null));
        l99 l99Var = new l99(context, null);
        this.h = l99Var;
        l99Var.setPadding(gl.M(6.0f), gl.M(4.0f), gl.M(6.0f), gl.M(54.0f));
        this.h.setClipToPadding(false);
        this.h.setHorizontalScrollBarEnabled(false);
        this.h.setVerticalScrollBarEnabled(false);
        this.h.setLayoutManager(new a66(1, false));
        this.h.setDrawingCacheEnabled(false);
        this.Q.addView(this.h, que.e(-1, -1, 51));
        l99 l99Var2 = this.h;
        byte b = 10;
        s20 s20Var = new s20(this, context, b);
        this.n = s20Var;
        l99Var2.setAdapter(s20Var);
        nrb.H(this.h, i, null);
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextColor(-8355712);
        this.s.setTextSize(1, 20.0f);
        this.s.setGravity(17);
        byte b2 = 8;
        this.s.setVisibility(8);
        this.s.setText(sc6.M0(2131747903, null));
        this.Q.addView(this.s, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.s.setOnTouchListener(new e02((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(8);
        this.Q.addView(this.r, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.r.addView(radialProgressView, que.e(-2, -2, 17));
        View view = new View(context);
        this.S = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.S.setTranslationY(gl.M(48.0f));
        this.Q.addView(this.S, que.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.M = frameLayout2;
        nrb.h(i, null, frameLayout2);
        this.M.setVisibility(4);
        this.M.setTranslationY(gl.M(48.0f));
        this.Q.addView(this.M, que.e(-1, 48, 83));
        this.M.setOnTouchListener(new e02((byte) 19));
        su3 su3Var = this.N;
        if (su3Var != null) {
            su3Var.o();
        }
        this.N = new su3(context, this.Q, null, 1, false, null);
        this.N.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ce7.s1(pdc.t0).H0())});
        this.N.setHint(sc6.M0(2131754447, null));
        hu3 editText = this.N.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.M.addView(this.N, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.N.setText(editable);
        }
        f36 f36Var = new f36((byte) 7, context, this);
        this.O = f36Var;
        f36Var.setFocusable(true);
        this.O.setFocusableInTouchMode(true);
        this.O.setVisibility(4);
        this.O.setScaleX(0.2f);
        this.O.setScaleY(0.2f);
        this.O.setAlpha(0.0f);
        this.Q.addView(this.O, que.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.P = new ImageView(context);
        this.P.setBackgroundDrawable(pqb.h0(gl.M(56.0f), pqb.w0(null, pqb.S5, false), pqb.w0(null, pqb.T5, false)));
        this.P.setImageResource(R.drawable.attach_send);
        this.P.setImportantForAccessibility(2);
        nrb.s(this.P, pqb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.P.setScaleType(ImageView.ScaleType.CENTER);
        this.P.setOutlineProvider(new xi(b2));
        this.O.addView(this.P, que.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.P.setOnClickListener(new ls7(this, b));
        this.P.setOnLongClickListener(new ys(this, b2));
        float M = gl.M(12.0f);
        TextPaint textPaint = this.T;
        textPaint.setTextSize(M);
        textPaint.setTypeface(gl.o());
        sb sbVar = new sb((byte) 25, context, this);
        this.R = sbVar;
        sbVar.setAlpha(0.0f);
        this.R.setScaleX(0.2f);
        this.R.setScaleY(0.2f);
        this.Q.addView(this.R, que.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.x != 0) {
            this.N.setVisibility(8);
        }
        if (this.e && ((arrayList = this.d) == null || arrayList.isEmpty())) {
            this.r.setVisibility(0);
            this.h.setEmptyView(null);
        } else {
            this.r.setVisibility(8);
            this.h.setEmptyView(this.s);
        }
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ep7.r2) {
            if (i == ep7.s) {
                removeSelfFromStack(true);
                return;
            }
            return;
        }
        if (this.classGuid == ((Integer) objArr[0]).intValue()) {
            byte b = this.x;
            if (b == 1 || b == 2 || b == 10 || !this.y) {
                this.d = (ArrayList) objArr[2];
            } else {
                this.d = (ArrayList) objArr[1];
            }
            FrameLayout frameLayout = this.r;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            l99 l99Var = this.h;
            if (l99Var != null && l99Var.getEmptyView() == null) {
                this.h.setEmptyView(this.s);
            }
            s20 s20Var = this.n;
            if (s20Var != null) {
                s20Var.f();
            }
            this.e = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.h, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.X9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        su3 su3Var = this.N;
        if (su3Var == null || !su3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        su3Var.k(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l99 l99Var = this.h;
        if (l99Var != null) {
            l99Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 8));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        byte b = this.x;
        if (b == 1 || b == 2 || b == 10 || !this.y) {
            arrayList = MediaController.d2;
            this.d = arrayList;
        } else {
            arrayList = MediaController.c2;
            this.d = arrayList;
        }
        this.e = arrayList == null;
        MediaController.R(this.classGuid);
        ep7.e().b(this, ep7.r2);
        ep7.f(this.currentAccount).b(this, ep7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        su3 su3Var = this.N;
        if (su3Var != null) {
            su3Var.o();
        }
        ep7.e().n(this, ep7.r2);
        ep7.f(this.currentAccount).n(this, ep7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.n;
        if (s20Var != null) {
            s20Var.f();
        }
        su3 su3Var = this.N;
        if (su3Var != null) {
            su3Var.s();
        }
        l99 l99Var = this.h;
        if (l99Var != null) {
            l99Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 8));
        }
    }
}
