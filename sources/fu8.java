// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fu8 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final yc4 d;
    public final du8 e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ PremiumPreviewFragment n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu8(PremiumPreviewFragment premiumPreviewFragment, Context context) {
        super(context);
        this.n = premiumPreviewFragment;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        boolean z = premiumPreviewFragment.k0;
        int i = z ? yv7.E2 : yv7.T2;
        addView(frameLayout, nqh.r(i, i, 1));
        boolean z2 = false;
        yc4 yc4Var = new yc4(this, context, premiumPreviewFragment.l0 ? 1 : 0, z ? 1 : 0, context);
        this.d = yc4Var;
        frameLayout.addView(yc4Var, nqh.c(-1.0f, -1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        addView(textView, nqh.q(-2, -2, 0.0f, 1, 16, z ? 8 : 20, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        textView2.setGravity(1);
        addView(textView2, nqh.q(-1, -2, 0.0f, 1, 16, 7, 16, 0));
        du8 du8Var = new du8(this, context);
        this.e = du8Var;
        du8Var.setOverScrollMode(2);
        du8Var.setLayoutManager(new tb6());
        du8Var.setAdapter(new m82(this, context, z2, (byte) 18));
        du8Var.setOnItemClickListener(new dl4(this, (byte) 24));
        du8Var.setSelectorTransformer(new sw0(this, new Path(), new float[8], (byte) 2));
        setClipChildren(false);
        setClipToPadding(false);
        addView(du8Var, nqh.k(12.0f, 16.0f, 12.0f, 4.0f, -1, -2));
        a();
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00c0, code lost:
    
        if (j$.util.Objects.equals(r5, (r7 == null || (r7 = r7.transaction) == null) ? null : r7.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1")) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00cc, code lost:
    
        r2.clear();
        r1.f = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00ca, code lost:
    
        if (r5.a.months == 12) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        long j;
        PremiumPreviewFragment premiumPreviewFragment = this.n;
        ArrayList arrayList = premiumPreviewFragment.d;
        arrayList.clear();
        premiumPreviewFragment.e = -1;
        premiumPreviewFragment.f = null;
        if (premiumPreviewFragment.getMediaDataController().H != null) {
            ArrayList<dkc> arrayList2 = premiumPreviewFragment.getMediaDataController().H.period_options;
            int size = arrayList2.size();
            int i = 0;
            j = 0;
            while (i < size) {
                dkc dkcVar = arrayList2.get(i);
                i++;
                dkc dkcVar2 = dkcVar;
                if (premiumPreviewFragment.getUserConfig().p() && !dkcVar2.can_purchase_upgrade && !dkcVar2.current) {
                }
                hu8 hu8Var = new hu8(dkcVar2);
                arrayList.add(hu8Var);
                if (premiumPreviewFragment.n0 && dkcVar2.months == 12) {
                    premiumPreviewFragment.e = arrayList.size() - 1;
                }
                if (dkcVar2.current) {
                    premiumPreviewFragment.f = hu8Var;
                }
                if (y21.b() && hu8Var.i() > j) {
                    j = hu8Var.i();
                }
            }
        } else {
            j = 0;
        }
        if (y21.b() && premiumPreviewFragment.getUserConfig().p()) {
            arrayList.clear();
            premiumPreviewFragment.f = null;
        } else {
            if (!y21.b() && premiumPreviewFragment.f != null) {
                String str = ck0.h().e;
                dkc dkcVar3 = premiumPreviewFragment.f.a;
            }
            hu8 hu8Var2 = premiumPreviewFragment.f;
            if (hu8Var2 != null) {
            }
        }
        if (y21.b()) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList.get(i2);
                i2++;
                ((hu8) obj).e = j;
            }
        } else if (ck0.h().j() && ck0.l != null) {
            int size3 = arrayList.size();
            boolean z = false;
            int i3 = 0;
            long j2 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                hu8 hu8Var3 = (hu8) obj2;
                hu8Var3.f = ck0.l;
                if (hu8Var3.i() > j2) {
                    j2 = hu8Var3.i();
                }
                hu8Var3.a();
                if (hu8Var3.g != null) {
                    z = true;
                }
            }
            if (z) {
                int i4 = 0;
                while (i4 < arrayList.size()) {
                    hu8 hu8Var4 = (hu8) arrayList.get(i4);
                    hu8Var4.a();
                    if (hu8Var4.g == null) {
                        arrayList.remove(i4);
                        i4--;
                    }
                    i4++;
                }
            }
            int size4 = arrayList.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = arrayList.get(i5);
                i5++;
                ((hu8) obj3).e = j2;
            }
        }
        if (premiumPreviewFragment.e == -1) {
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                if (((hu8) arrayList.get(i6)).a.months == 12) {
                    premiumPreviewFragment.e = i6;
                    break;
                }
                i6++;
            }
            if (premiumPreviewFragment.e == -1) {
                premiumPreviewFragment.e = 0;
            }
        }
        premiumPreviewFragment.G0(false);
        this.e.getAdapter().f();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        boolean z2;
        du8 du8Var;
        PremiumPreviewFragment premiumPreviewFragment = this.n;
        boolean z3 = premiumPreviewFragment.k0;
        TextView textView = this.a;
        TextView textView2 = this.b;
        if (!z3) {
            textView.setText(ki6.M0(premiumPreviewFragment.t0 ? 2131743677 : 2131743680, null));
            textView2.setText(nm.X2(ki6.M0((premiumPreviewFragment.getUserConfig().p() || premiumPreviewFragment.t0) ? 2131743678 : 2131743676, null)));
        } else if (z3) {
            textView.setText(ki6.M0(premiumPreviewFragment.t0 ? 2131743677 : 2131743701, null));
            textView2.setText(nm.X2(ki6.M0((premiumPreviewFragment.getUserConfig().p() || premiumPreviewFragment.t0) ? 2131743699 : 2131743696, null)));
        }
        textView2.getLayoutParams().width = Math.min(nm.q.x - nm.M(42.0f), ym5.a(textView2.getText(), textView2.getPaint()));
        if (!premiumPreviewFragment.t0) {
            boolean z4 = y21.a;
            if (premiumPreviewFragment.d.size() > 1) {
                z = false;
                z2 = this.f;
                du8Var = this.e;
                if (z2 || !z) {
                    du8Var.setVisibility(z ? 8 : 0);
                    this.f = true;
                } else if (du8Var.getVisibility() == 0 && z && this.h == z) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
                    byte b = 5;
                    duration.addUpdateListener(new tl(this, du8Var, duration, b));
                    duration.addListener(new e98((Object) this, (Object) du8Var, b));
                    duration.setInterpolator(h63.f);
                    duration.start();
                }
                this.h = !z;
            }
        }
        z = true;
        z2 = this.f;
        du8Var = this.e;
        if (z2) {
        }
        du8Var.setVisibility(z ? 8 : 0);
        this.f = true;
        this.h = !z;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
