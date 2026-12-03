// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class l9 extends FrameLayout implements wy4, ptb {
    public final int a;
    public final vn b;
    public final vn c;
    public final k9 d;
    public ArrayList e;
    public boolean f;

    public l9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout l = zt2.l(activity, 1);
        vn vnVar = new vn(activity, false, false, false);
        this.b = vnVar;
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setTypeface(pl.o());
        vnVar.setTranslationY(-pl.M(1.0f));
        l.addView(vnVar, sye.o(-1, 18));
        vn vnVar2 = new vn(activity, false, false, false);
        this.c = vnVar2;
        vnVar2.setTextSize(pl.M(13.0f));
        l.addView(vnVar2, sye.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        k9 k9Var = new k9(activity, i);
        this.d = k9Var;
        k9Var.b(299L);
        addView(l, sye.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(k9Var, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = wtb.L0(false);
        qub M = uub.M(wtb.i6);
        setBackground(L0);
        uub.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override // wy4
    public final void c(ArrayList arrayList) {
        vn vnVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        k9 k9Var = this.d;
        if (size == 1) {
            uy4 uy4Var = (uy4) this.e.get(0);
            uy4Var.getClass();
            if (uy4Var.g(ConnectionsManager.getInstance(ygc.t0).getCurrentTime())) {
                k9Var.a(uy4Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = uy4Var.f;
                k9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            k9Var.f = 0;
            k9Var.c.b();
            k9Var.a.t(qf6.M0(2131750289, null), true, true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size2 = this.e.size();
        if (size2 == 0) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            vnVar = this.b;
            if (i >= size2) {
                break;
            }
            uy4 uy4Var2 = (uy4) this.e.get(i);
            boolean g = uy4Var2.g(currentTime);
            int i2 = size2;
            long j = uy4Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new pm(j, vnVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = uy4Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = qf6.M0(2131750354, null);
            } else {
                str = null;
                a02 = qf6.a0(null, null, 2131750353, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? qf6.M0(2131750372, null) : qf6.a0(null, null, 2131750371, Integer.valueOf(i3))));
        }
        vnVar.c(spannableStringBuilder, true, true);
        this.f = false;
        vn vnVar2 = this.c;
        if (z) {
            vnVar2.setText(qf6.M0(2131750366, str));
        } else if (z2) {
            vnVar2.setText(qf6.M0(2131750365, str));
            this.f = true;
        } else if (i3 > 1) {
            vnVar2.setText(qf6.M0(2131750361, str));
        } else {
            int i4 = ((uy4) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = qf6.M0(2131750364, str);
            } else if (i4 == 2) {
                a0 = qf6.M0(2131750363, str);
            } else if (i4 == 3) {
                a0 = qf6.M0(2131750362, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = qf6.a0(null, null, 2131750356, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = qf6.a0(null, null, 2131750359, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = qf6.a0(null, null, 2131750355, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = qf6.a0(null, null, 2131750357, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = qf6.a0(null, null, 2131750355, Integer.valueOf(i4));
                }
                vnVar2.setText(qf6.a0(str2, str2, 2131750360, a0));
            }
            str2 = str;
            vnVar2.setText(qf6.a0(str2, str2, 2131750360, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        yy4.c(i).f.add(this);
        c(yy4.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yy4.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        this.b.setTextColor(wtb.w0(null, wtb.G6, false));
        this.c.setTextColor(wtb.w0(null, this.f ? wtb.q7 : wtb.y6, false));
        invalidate();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
