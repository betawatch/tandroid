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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fc8 extends e implements jr7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final ov1 I;
    public byte J;
    public boolean K;
    public m8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public a8[] N;
    public FrameLayout O;
    public uv3 P;
    public g56 Q;
    public ImageView R;
    public dc8 S;
    public sb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public ec8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final dp e;
    public final lw4 f;
    public boolean h;
    public byte n;
    public tb9 r;
    public c30 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public fc8(int i, boolean z, boolean z2, ov1 ov1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new dp((byte) 4);
        this.f = new lw4(new WeakReference(this), new at7((byte) 29));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = ov1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void Y(ir6 ir6Var) {
        if (ir6Var != null) {
            td8 td8Var = new td8(0, ir6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            td8Var.d = text;
            uv3 uv3Var = td8Var.e0;
            if (uv3Var != null) {
                uv3Var.setText(text);
            }
            td8Var.t0 = new fo3((Object) this, (byte) 24);
            td8Var.j0(this.J, this.K);
            presentFragment(td8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (!z) {
            td8 td8Var2 = new td8(0, ir6Var, hashMap, arrayList, b, z2, this.I, false);
            Editable text2 = this.P.getText();
            this.a = text2;
            td8Var2.d = text2;
            uv3 uv3Var2 = td8Var2.e0;
            if (uv3Var2 != null) {
                uv3Var2.setText(text2);
            }
            td8Var2.t0 = new cc8(this, hashMap, arrayList, (byte) 0);
            td8Var2.j0(this.J, this.K);
            presentFragment(td8Var2);
            return;
        }
        be8 be8Var = new be8(hashMap, arrayList, b, z2, this.I);
        Editable text3 = this.P.getText();
        this.a = text3;
        td8 td8Var3 = be8Var.a;
        if (td8Var3 != null) {
            td8Var3.d = text3;
            uv3 uv3Var3 = td8Var3.e0;
            if (uv3Var3 != null) {
                uv3Var3.setText(text3);
            }
        }
        cc8 cc8Var = new cc8(this, hashMap, arrayList, (byte) 1);
        td8Var3.t0 = cc8Var;
        td8 td8Var4 = be8Var.b;
        td8Var4.t0 = cc8Var;
        td8Var3.u0 = new tq3(be8Var);
        td8Var4.u0 = new uh4((Object) be8Var, (byte) 28);
        byte b2 = this.J;
        boolean z3 = this.K;
        td8Var3.j0(b2, z3);
        td8Var4.j0(b2, z3);
        presentFragment(be8Var);
    }

    public final void Z(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.Y == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            mca mcaVar = new mca();
            arrayList2.add(mcaVar);
            if (obj instanceof sr6) {
                sr6 sr6Var = (sr6) obj;
                String str = sr6Var.h;
                if (str != null) {
                    mcaVar.c = str;
                } else {
                    mcaVar.c = sr6Var.I;
                }
                mcaVar.e = sr6Var.c;
                mcaVar.f = sr6Var.g;
                mcaVar.k = sr6Var.s;
                mcaVar.o = sr6Var.b;
                CharSequence charSequence = sr6Var.a;
                mcaVar.d = charSequence != null ? charSequence.toString() : null;
                mcaVar.i = sr6Var.n;
                mcaVar.j = sr6Var.r;
                mcaVar.h = sr6Var.x;
            } else if (obj instanceof wr6) {
                wr6 wr6Var = (wr6) obj;
                String str2 = wr6Var.h;
                if (str2 != null) {
                    mcaVar.c = str2;
                } else {
                    mcaVar.l = wr6Var;
                }
                mcaVar.e = wr6Var.c;
                mcaVar.f = wr6Var.g;
                mcaVar.k = wr6Var.s;
                CharSequence charSequence2 = wr6Var.I;
                mcaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                mcaVar.i = wr6Var.n;
                mcaVar.j = wr6Var.r;
                mcaVar.h = wr6Var.x;
                TLRPC.BotInlineResult botInlineResult = wr6Var.N;
                if (botInlineResult != null && wr6Var.H) {
                    mcaVar.m = botInlineResult;
                    mcaVar.n = wr6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.Y.d(arrayList2);
    }

    public final void a0(boolean z) {
        if (z == (this.O.getTag() != null)) {
            return;
        }
        this.O.setTag(z ? 1 : null);
        if (this.P.getEditText().isFocused()) {
            gl.u1(this.P.getEditText());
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
        this.O.setTranslationY(z ? 0.0f : gl.M(48.0f));
        this.U.setTranslationY(z ? 0.0f : gl.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.da));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = ctb.h5;
        aub.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = ctb.j5;
        aub.l(aVar2, 5, i2, null);
        aub.l(this.actionBar, 1, i2, null);
        aub.l(this.actionBar, 3, ctb.I5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 18));
        r6 x = this.actionBar.x();
        if (this.F) {
            x.a(2, R.drawable.outline_header_search).setContentDescription(ve6.M0(2131745556, null));
        }
        r7 a = x.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(ve6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, ve6.M0(2131747515, null));
        dc8 dc8Var = new dc8(this, context);
        this.S = dc8Var;
        aub.h(i, null, dc8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(ve6.M0(2131750437, null));
        tb9 tb9Var = new tb9(context, null);
        this.r = tb9Var;
        tb9Var.setPadding(gl.M(6.0f), gl.M(4.0f), gl.M(6.0f), gl.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new b86(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, uxe.e(-1, -1, 51));
        tb9 tb9Var2 = this.r;
        byte b = 10;
        c30 c30Var = new c30(this, context, b);
        this.s = c30Var;
        tb9Var2.setAdapter(c30Var);
        aub.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        byte b2 = 8;
        this.x.setVisibility(8);
        this.x.setText(ve6.M0(2131747903, null));
        this.S.addView(this.x, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new q02((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, uxe.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.U.setTranslationY(gl.M(48.0f));
        this.S.addView(this.U, uxe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        aub.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(gl.M(48.0f));
        this.S.addView(this.O, uxe.e(-1, 48, 83));
        this.O.setOnTouchListener(new q02((byte) 19));
        uv3 uv3Var = this.P;
        if (uv3Var != null) {
            uv3Var.q();
        }
        this.P = new uv3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(fg7.s1(bgc.t0).H0())});
        this.P.setHint(ve6.M0(2131754447, null));
        gv3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        g56 g56Var = new g56((byte) 7, context, this);
        this.Q = g56Var;
        g56Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, uxe.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(ctb.h0(gl.M(56.0f), ctb.w0(null, ctb.S5, false), ctb.w0(null, ctb.T5, false)));
        this.R.setImageResource(R.drawable.attach_send);
        this.R.setImportantForAccessibility(2);
        aub.s(this.R, ctb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new xi(b2));
        this.Q.addView(this.R, uxe.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new xu7(this, b));
        this.R.setOnLongClickListener(new xs(this, b2));
        float M = gl.M(12.0f);
        TextPaint textPaint = this.V;
        textPaint.setTextSize(M);
        textPaint.setTypeface(gl.o());
        sb sbVar = new sb((byte) 25, context, this);
        this.T = sbVar;
        sbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, uxe.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.X9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        uv3 uv3Var = this.P;
        if (uv3Var == null || !uv3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        uv3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        tb9 tb9Var = this.r;
        if (tb9Var != null) {
            tb9Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 8));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        ow4 a = ow4.a();
        ArrayList arrayList2 = a.c;
        lw4 lw4Var = this.f;
        if (!arrayList2.contains(lw4Var)) {
            arrayList2.add(lw4Var);
        }
        kw4 kw4Var = a.d;
        bc8 bc8Var = new bc8(this, 0 == true ? 1 : 0);
        dp dpVar = this.e;
        dpVar.q(kw4Var, bc8Var);
        if (((kw4) dpVar.b) != null) {
            byte b = this.E;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.F) ? (ArrayList) dpVar.e : (ArrayList) dpVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        nr7.f(this.currentAccount).b(this, nr7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        uv3 uv3Var = this.P;
        if (uv3Var != null) {
            uv3Var.q();
        }
        ow4.a().c(this.f);
        nr7.f(this.currentAccount).n(this, nr7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        c30 c30Var = this.s;
        if (c30Var != null) {
            c30Var.f();
        }
        uv3 uv3Var = this.P;
        if (uv3Var != null) {
            uv3Var.v();
        }
        tb9 tb9Var = this.r;
        if (tb9Var != null) {
            tb9Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 8));
        }
    }
}
