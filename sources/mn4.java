// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mn4 extends e11 {
    public int R1;
    public final cp7 S1;
    public final ArrayList T1;
    public final FrameLayout U1;
    public ln4 V1;
    public final TextView W1;
    public final ArrayList X1;
    public final ArrayList Y1;

    public mn4(e eVar, cp7 cp7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.T1 = arrayList2;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.S1 = cp7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        Y0(false);
        this.n1.setTitle(V0(null));
        E(fqd.v0(null, fqd.b5, false));
        this.R1 = this.I0;
        TextView textView = new TextView(getContext());
        this.W1 = textView;
        textView.setTextSize(1, 14.0f);
        hrd.X(textView, fqd.Bi, null);
        textView.setTypeface(an.o());
        textView.setBackground(xpd.f(fqd.xi, 8.0f));
        textView.setText(oo6.M0(2131750564, null));
        textView.setGravity(17);
        textView.setOnClickListener(new ok3(this, (byte) 13));
        FrameLayout.LayoutParams d = hyg.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.U1 = frameLayout;
        this.b.addView(frameLayout, hyg.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        X0();
    }

    public static void W0(e eVar, cp7 cp7Var, ap4 ap4Var) {
        long currentTimeMillis = System.currentTimeMillis();
        zyc zycVar = new zyc();
        t2c t2cVar = new t2c();
        zycVar.chatlist = t2cVar;
        t2cVar.filter_id = cp7Var.a;
        eVar.getConnectionsManager().sendRequest(zycVar, new wv0((Object) eVar, (Object) cp7Var, (Object) ap4Var, currentTimeMillis, (byte) 1));
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        ln4 ln4Var = new ln4(this);
        this.V1 = ln4Var;
        return ln4Var;
    }

    @Override // e11
    public final CharSequence F0() {
        return V0(null);
    }

    @Override // e11
    public final void L0(c5b c5bVar) {
        pn9 pn9Var = this.m1;
        pn9Var.setOverScrollMode(2);
        pn9Var.setOnItemClickListener(new t(this, (byte) 29));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        pn9Var.setItemAnimator(kh3Var);
    }

    public final void U0() {
        cp7 cp7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            cp7Var = this.S1;
            int size = cp7Var.h.size();
            eVar = this.q1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) cp7Var.h.get(i)).longValue();
            if (longValue < 0 && yn4.r0(eVar.getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().n1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new vm4(cp7Var, null));
            return;
        }
        xyc xycVar = new xyc();
        t2c t2cVar = new t2c();
        xycVar.chatlist = t2cVar;
        t2cVar.filter_id = cp7Var.a;
        xycVar.peers = arrayList;
        xycVar.title = "";
        eVar.getConnectionsManager().sendRequest(xycVar, new sg(this, (byte) 26));
    }

    public final CharSequence V0(y7b y7bVar) {
        Object obj;
        cp7 cp7Var = this.S1;
        if (cp7Var != null) {
            Paint.FontMetricsInt fontMetricsInt = y7bVar == null ? null : y7bVar.getPaint().getFontMetricsInt();
            obj = hh7.O5(o24.m(new SpannableStringBuilder(cp7Var.b), fontMetricsInt, false, null, 0), cp7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return oo6.V(null, null, 2131750561, obj);
    }

    public final void X0() {
        ArrayList arrayList = this.T1;
        this.W1.setVisibility(arrayList.isEmpty() ? 0 : 8);
        this.m1.setPadding(an.M(6.0f), 0, an.M(6.0f), arrayList.isEmpty() ? an.M(68.0f) : 0);
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.X1;
        arrayList.clear();
        ArrayList arrayList2 = this.Y1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        qn4 qn4Var = new qn4(0, false);
        qn4Var.d = null;
        arrayList2.add(qn4Var);
        ArrayList arrayList3 = this.T1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(qn4.d(null));
            arrayList2.add(new qn4(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                qn4 qn4Var2 = new qn4(7, false);
                qn4Var2.m = tL_exportedChatlistInvite;
                arrayList2.add(qn4Var2);
            }
        }
        ln4 ln4Var = this.V1;
        if (ln4Var != null) {
            if (z) {
                ln4Var.E(arrayList, arrayList2);
            } else {
                this.m1.getAdapter().f();
            }
        }
    }

    @Override // d01
    public final void m0() {
        int v0;
        super.m0();
        try {
            if (this.I0 != this.R1 || (v0 = fqd.v0(null, fqd.b5, false)) == this.I0) {
                return;
            }
            E(v0);
            this.R1 = this.I0;
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
