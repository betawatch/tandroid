// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bd extends LinearLayout {
    public final ad a;
    public final pn9 b;
    public final zc c;
    public final View d;
    public final View e;
    public final LinearLayout f;
    public final ip h;
    public final wc n;
    public int r;
    public ed s;
    public final /* synthetic */ fd w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(fd fdVar, Context context) {
        super(context);
        this.w = fdVar;
        this.r = -1;
        byte b = 1;
        setOrientation(1);
        int i = fqd.y8;
        bqd bqdVar = fdVar.d;
        int u0 = fqd.u0(i, bqdVar);
        int q1 = fqd.q1(0.5f, u0);
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView l = jl4.l(context, R.drawable.smiles_inputsearch);
        l.setScaleType(ImageView.ScaleType.CENTER);
        l.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(l, hyg.d(24, 24.0f, (oo6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        byte b2 = 0;
        ad adVar = new ad(context, b2);
        this.a = adVar;
        adVar.setTextSize(1, 16.0f);
        adVar.setTextColor(u0);
        adVar.setHintTextColor(q1);
        adVar.setCursorColor(fqd.u0(fqd.xi, bqdVar));
        adVar.setCursorSize(an.M(18.0f));
        adVar.setCursorWidth(1.5f);
        adVar.setBackground(null);
        adVar.setPadding(0, 0, 0, 0);
        adVar.setSingleLine();
        adVar.setInputType(524289);
        adVar.setImeOptions(268435459);
        adVar.setHint(oo6.M0(2131754272, null));
        adVar.setGravity((oo6.a0 ? 5 : 3) | 16);
        adVar.setOnEditorActionListener(new t6(this, b));
        adVar.addTextChangedListener(new d7(this, b));
        frameLayout.addView(adVar, hyg.d(-1, -1.0f, q28.D1, 52.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, hyg.o(-1, 48));
        View view = new View(context);
        this.d = view;
        view.setBackgroundColor(fqd.q1(0.1f, u0));
        addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, an.M(0.5f))));
        pn9 pn9Var = new pn9(context, bqdVar);
        this.b = pn9Var;
        pn9Var.setLayoutManager(new vh6());
        zc zcVar = new zc(fdVar, b2);
        this.c = zcVar;
        pn9Var.setAdapter(zcVar);
        pn9Var.setVerticalScrollBarEnabled(false);
        pn9Var.setOverScrollMode(2);
        pn9Var.setItemAnimator(null);
        pn9Var.setClipToPadding(false);
        pn9Var.setPadding(0, an.M(2.0f), 0, an.M(2.0f));
        pn9Var.setSelectorDrawableColor(fqd.q1(0.06f, u0));
        pn9Var.setOnItemClickListener(new t(this, r12));
        pn9Var.l(new x(this, (byte) 2));
        addView(pn9Var, hyg.o(-1, 0));
        View view2 = new View(context);
        this.e = view2;
        view2.setBackgroundColor(bqdVar != null ? bqdVar.a() : fqd.I.o() ? 1023410176 : 251658240);
        addView(view2, hyg.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 8));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), an.M(14.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(u0);
        textView.setText(oo6.M0(2131754280, null));
        frameLayout2.addView(textView, hyg.e(-2, -2, (oo6.a0 ? 5 : 3) | 16));
        ip ipVar = new ip(context, false, true, true);
        this.h = ipVar;
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTextColor(u0);
        ipVar.setGravity(oo6.a0 ? 3 : 5);
        ipVar.b(0.6f, 240L, c93.h);
        frameLayout2.addView(ipVar, hyg.e(q28.E1, 20, (oo6.a0 ? (byte) 3 : (byte) 5) | 16));
        linearLayout.addView(frameLayout2, hyg.o(-1, 20));
        wc wcVar = new wc(context, bqdVar);
        this.n = wcVar;
        wcVar.setListener(new l0(this, (byte) 9));
        linearLayout.addView(wcVar, hyg.k(-14.0f, -4.0f, -14.0f, -14.0f, -1, 56));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, hyg.o(-1, 84));
    }

    public final void a() {
        vh6 vh6Var;
        fd fdVar = this.w;
        if (fdVar.N || fdVar.M || (vh6Var = (vh6) this.b.getLayoutManager()) == null || vh6Var.M0() < this.c.b() - 4) {
            return;
        }
        fdVar.o(false);
    }

    public final void b(int i, boolean z) {
        String M0;
        int i2 = this.r;
        if (i2 == i) {
            return;
        }
        boolean z2 = false;
        boolean z3 = i > i2;
        this.r = i;
        String str = qc.i[i];
        str.getClass();
        switch (str) {
            case "expert":
                M0 = oo6.M0(2131754279, null);
                break;
            case "fast":
                M0 = oo6.M0(2131754278, null);
                break;
            case "ultra":
                M0 = oo6.M0(2131754275, null);
                break;
            default:
                M0 = oo6.M0(2131754277, null);
                break;
        }
        if (z && isAttachedToWindow()) {
            z2 = true;
        }
        this.h.c(M0, z2, !z3);
    }

    public final void c() {
        fd fdVar = this.w;
        ArrayList arrayList = fdVar.T;
        ArrayList arrayList2 = fdVar.V;
        arrayList2.clear();
        boolean z = TextUtils.isEmpty(fdVar.K) && !arrayList.isEmpty();
        if (z) {
            arrayList2.add(new cd(3, null, oo6.M0(2131754269, null)));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tgc tgcVar = (tgc) obj;
                tgc e = fd.e(tgcVar.id, fdVar.Q);
                if (e != null) {
                    tgcVar = e;
                }
                arrayList2.add(new cd(0, tgcVar, null));
            }
            arrayList2.add(new cd(3, null, oo6.M0(2131754271, null)));
        }
        ArrayList arrayList3 = fdVar.J;
        int size2 = arrayList3.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            tgc tgcVar2 = (tgc) obj2;
            if (!z || fd.e(tgcVar2.id, arrayList) == null) {
                arrayList2.add(new cd(0, tgcVar2, null));
                i2++;
            }
        }
        if (fdVar.N || !fdVar.M) {
            arrayList2.add(new cd(1, null, null));
        } else if (i2 == 0 && !z) {
            arrayList2.add(new cd(2, null, null));
        }
        this.c.f();
        requestLayout();
    }

    public final void d(boolean z) {
        fd fdVar = this.w;
        TL_agent.settings settingsVar = fdVar.y.d;
        int i = (settingsVar == null || !settingsVar.effort_supported) ? 8 : 0;
        LinearLayout linearLayout = this.f;
        if (linearLayout.getVisibility() != i) {
            this.e.setVisibility(i);
            linearLayout.setVisibility(i);
            requestLayout();
        }
        String b = fdVar.y.b();
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                i2 = 1;
                break;
            } else if (TextUtils.equals(qc.i[i2], b)) {
                break;
            } else {
                i2++;
            }
        }
        b(i2, z);
        wc wcVar = this.n;
        if (wcVar.H || wcVar.I) {
            return;
        }
        ValueAnimator valueAnimator = wcVar.s;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            float f = i2;
            if (Math.abs(wcVar.e - f) >= 0.001f) {
                if (z) {
                    wcVar.a(i2);
                    return;
                }
                wcVar.e = f;
                boolean z2 = f > ((float) wcVar.b) - 1.5f;
                wcVar.r = z2;
                wcVar.n = z2 ? 1.0f : 0.0f;
                wcVar.invalidate();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        int M;
        float f3 = 48.0f;
        int max = Math.max(1, an.M(0.5f)) + an.M(48.0f);
        fd fdVar = this.w;
        TL_agent.settings settingsVar = fdVar.y.d;
        if (settingsVar != null && settingsVar.effort_supported) {
            max += an.M(96.0f);
        }
        int size = View.MeasureSpec.getMode(i2) == 0 ? ConnectionsManager.DEFAULT_DATACENTER_ID : View.MeasureSpec.getSize(i2);
        int M2 = an.M(4.0f);
        ArrayList arrayList = fdVar.V;
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                f = 55.0f;
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            cd cdVar = (cd) obj;
            tgc tgcVar = cdVar.b;
            if (tgcVar != null) {
                int size3 = View.MeasureSpec.getSize(i);
                ed edVar = this.s;
                if (edVar == null) {
                    f2 = f3;
                    edVar = new ed(fdVar, getContext());
                    this.s = edVar;
                } else {
                    f2 = f3;
                }
                String str = fdVar.P;
                if (str == null) {
                    TL_agent.settings settingsVar2 = fdVar.y.d;
                    str = settingsVar2 != null ? settingsVar2.model : null;
                }
                f = 55.0f;
                edVar.a(tgcVar, TextUtils.equals(tgcVar.id, str));
                this.s.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), 0);
                M = this.s.getMeasuredHeight();
            } else {
                f2 = f3;
                f = 55.0f;
                byte b = cdVar.a;
                M = b != 2 ? b != 3 ? an.M(55.0f) : an.M(26.0f) : an.M(f2);
            }
            M2 += M;
            if (M2 > an.M(305.0f)) {
                break;
            } else {
                f3 = f2;
            }
        }
        if (!fdVar.M || fdVar.N) {
            M2 = an.M(305.0f);
        }
        int max2 = Math.max(an.M(f), Math.min(Math.min(M2, an.M(305.0f)), size - max));
        this.b.getLayoutParams().height = max2;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(max + max2, TLObject.FLAG_30));
    }
}
