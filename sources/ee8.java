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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ee8 extends e implements nt7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final bw1 I;
    public byte J;
    public boolean K;
    public n8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public b8[] N;
    public FrameLayout O;
    public pw3 P;
    public k66 Q;
    public ImageView R;
    public ce8 S;
    public tb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public de8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final rp e;
    public final ox4 f;
    public boolean h;
    public byte n;
    public td9 r;
    public q30 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public ee8(int i, boolean z, boolean z2, bw1 bw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new rp((byte) 4);
        this.f = new ox4(new WeakReference(this), new ab8((byte) 3));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = bw1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void Z(ms6 ms6Var) {
        if (ms6Var != null) {
            sf8 sf8Var = new sf8(0, ms6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            sf8Var.d = text;
            pw3 pw3Var = sf8Var.e0;
            if (pw3Var != null) {
                pw3Var.setText(text);
            }
            sf8Var.t0 = new or3(this);
            sf8Var.k0(this.J, this.K);
            presentFragment(sf8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (!z) {
            sf8 sf8Var2 = new sf8(0, ms6Var, hashMap, arrayList, b, z2, this.I, false);
            Editable text2 = this.P.getText();
            this.a = text2;
            sf8Var2.d = text2;
            pw3 pw3Var2 = sf8Var2.e0;
            if (pw3Var2 != null) {
                pw3Var2.setText(text2);
            }
            sf8Var2.t0 = new be8(this, hashMap, arrayList, (byte) 0);
            sf8Var2.k0(this.J, this.K);
            presentFragment(sf8Var2);
            return;
        }
        ag8 ag8Var = new ag8(hashMap, arrayList, b, z2, this.I);
        Editable text3 = this.P.getText();
        this.a = text3;
        sf8 sf8Var3 = ag8Var.a;
        if (sf8Var3 != null) {
            sf8Var3.d = text3;
            pw3 pw3Var3 = sf8Var3.e0;
            if (pw3Var3 != null) {
                pw3Var3.setText(text3);
            }
        }
        be8 be8Var = new be8(this, hashMap, arrayList, (byte) 1);
        sf8Var3.t0 = be8Var;
        sf8 sf8Var4 = ag8Var.b;
        sf8Var4.t0 = be8Var;
        sf8Var3.u0 = new yi4((Object) ag8Var, (byte) 27);
        sf8Var4.u0 = new qj4((Object) ag8Var, (byte) 25);
        byte b2 = this.J;
        boolean z3 = this.K;
        sf8Var3.k0(b2, z3);
        sf8Var4.k0(b2, z3);
        presentFragment(ag8Var);
    }

    public final void a0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.Y == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            jea jeaVar = new jea();
            arrayList2.add(jeaVar);
            if (obj instanceof ws6) {
                ws6 ws6Var = (ws6) obj;
                String str = ws6Var.h;
                if (str != null) {
                    jeaVar.c = str;
                } else {
                    jeaVar.c = ws6Var.I;
                }
                jeaVar.e = ws6Var.c;
                jeaVar.f = ws6Var.g;
                jeaVar.k = ws6Var.s;
                jeaVar.o = ws6Var.b;
                CharSequence charSequence = ws6Var.a;
                jeaVar.d = charSequence != null ? charSequence.toString() : null;
                jeaVar.i = ws6Var.n;
                jeaVar.j = ws6Var.r;
                jeaVar.h = ws6Var.x;
            } else if (obj instanceof at6) {
                at6 at6Var = (at6) obj;
                String str2 = at6Var.h;
                if (str2 != null) {
                    jeaVar.c = str2;
                } else {
                    jeaVar.l = at6Var;
                }
                jeaVar.e = at6Var.c;
                jeaVar.f = at6Var.g;
                jeaVar.k = at6Var.s;
                CharSequence charSequence2 = at6Var.I;
                jeaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                jeaVar.i = at6Var.n;
                jeaVar.j = at6Var.r;
                jeaVar.h = at6Var.x;
                TLRPC.BotInlineResult botInlineResult = at6Var.N;
                if (botInlineResult != null && at6Var.H) {
                    jeaVar.m = botInlineResult;
                    jeaVar.n = at6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.Y.i(arrayList2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.da));
    }

    public final void b0(boolean z) {
        if (z == (this.O.getTag() != null)) {
            return;
        }
        this.O.setTag(z ? 1 : null);
        if (this.P.getEditText().isFocused()) {
            pl.v1(this.P.getEditText());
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
        this.O.setTranslationY(z ? 0.0f : pl.M(48.0f));
        this.U.setTranslationY(z ? 0.0f : pl.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = lvb.h5;
        jwb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = lvb.j5;
        jwb.l(aVar2, 5, i2, null);
        jwb.l(this.actionBar, 1, i2, null);
        jwb.l(this.actionBar, 3, lvb.I5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 18));
        r6 w = this.actionBar.w();
        if (this.F) {
            w.a(2, R.drawable.outline_header_search).setContentDescription(ag6.M0(2131745508, null));
        }
        s7 a = w.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(ag6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, ag6.M0(2131747470, null));
        ce8 ce8Var = new ce8(this, context);
        this.S = ce8Var;
        jwb.h(i, null, ce8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(ag6.M0(2131750437, null));
        td9 td9Var = new td9(context, null);
        this.r = td9Var;
        td9Var.setPadding(pl.M(6.0f), pl.M(4.0f), pl.M(6.0f), pl.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new g96(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, j0f.e(-1, -1, 51));
        td9 td9Var2 = this.r;
        q30 q30Var = new q30(this, context, (byte) 10);
        this.s = q30Var;
        td9Var2.setAdapter(q30Var);
        jwb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        byte b = 8;
        this.x.setVisibility(8);
        this.x.setText(ag6.M0(2131747858, null));
        this.S.addView(this.x, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new d12((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, j0f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.U.setTranslationY(pl.M(48.0f));
        this.S.addView(this.U, j0f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        jwb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(pl.M(48.0f));
        this.S.addView(this.O, j0f.e(-1, 48, 83));
        this.O.setOnTouchListener(new d12((byte) 19));
        pw3 pw3Var = this.P;
        if (pw3Var != null) {
            pw3Var.q();
        }
        this.P = new pw3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(kh7.s1(nic.t0).H0())});
        this.P.setHint(ag6.M0(2131754447, null));
        bw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        k66 k66Var = new k66((byte) 7, context, this);
        this.Q = k66Var;
        k66Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, j0f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(lvb.h0(pl.M(56.0f), lvb.w0(null, lvb.S5, false), lvb.w0(null, lvb.T5, false)));
        this.R.setImageResource(R.drawable.attach_send);
        this.R.setImportantForAccessibility(2);
        jwb.s(this.R, lvb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new gj(b));
        this.Q.addView(this.R, j0f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new is7(this, (byte) 11));
        this.R.setOnLongClickListener(new mt(this, b));
        float M = pl.M(12.0f);
        TextPaint textPaint = this.V;
        textPaint.setTextSize(M);
        textPaint.setTypeface(pl.o());
        tb tbVar = new tb((byte) 25, context, this);
        this.T = tbVar;
        tbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, j0f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.X9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        pw3 pw3Var = this.P;
        if (pw3Var == null || !pw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        pw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        td9 td9Var = this.r;
        if (td9Var != null) {
            td9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        rx4 a = rx4.a();
        ArrayList arrayList2 = a.c;
        ox4 ox4Var = this.f;
        if (!arrayList2.contains(ox4Var)) {
            arrayList2.add(ox4Var);
        }
        nx4 nx4Var = a.d;
        ae8 ae8Var = new ae8(this, 0 == true ? 1 : 0);
        rp rpVar = this.e;
        rpVar.q(nx4Var, ae8Var);
        if (((nx4) rpVar.b) != null) {
            byte b = this.E;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.F) ? (ArrayList) rpVar.e : (ArrayList) rpVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        rt7.f(this.currentAccount).b(this, rt7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        pw3 pw3Var = this.P;
        if (pw3Var != null) {
            pw3Var.q();
        }
        rx4.a().c(this.f);
        rt7.f(this.currentAccount).n(this, rt7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        q30 q30Var = this.s;
        if (q30Var != null) {
            q30Var.f();
        }
        pw3 pw3Var = this.P;
        if (pw3Var != null) {
            pw3Var.v();
        }
        td9 td9Var = this.r;
        if (td9Var != null) {
            td9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }
}
