// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nn4 extends e11 {
    public int R1;
    public final qp7 S1;
    public final ArrayList T1;
    public final FrameLayout U1;
    public mn4 V1;
    public final TextView W1;
    public final ArrayList X1;
    public final ArrayList Y1;

    public nn4(e eVar, qp7 qp7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.T1 = arrayList2;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.S1 = qp7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        Y0(false);
        this.n1.setTitle(V0(null));
        E(ord.v0(null, ord.b5, false));
        this.R1 = this.I0;
        TextView textView = new TextView(getContext());
        this.W1 = textView;
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.Bi, null);
        textView.setTypeface(an.o());
        textView.setBackground(grd.f(ord.xi, 8.0f));
        textView.setText(qo6.M0(2131750564, null));
        textView.setGravity(17);
        textView.setOnClickListener(new pk3(this, (byte) 13));
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.U1 = frameLayout;
        this.b.addView(frameLayout, tzg.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        X0();
    }

    public static void W0(e eVar, qp7 qp7Var, bp4 bp4Var) {
        long currentTimeMillis = System.currentTimeMillis();
        h0d h0dVar = new h0d();
        a4c a4cVar = new a4c();
        h0dVar.chatlist = a4cVar;
        a4cVar.filter_id = qp7Var.a;
        eVar.getConnectionsManager().sendRequest(h0dVar, new wv0((Object) eVar, (Object) qp7Var, (Object) bp4Var, currentTimeMillis, (byte) 1));
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        mn4 mn4Var = new mn4(this);
        this.V1 = mn4Var;
        return mn4Var;
    }

    @Override // e11
    public final CharSequence F0() {
        return V0(null);
    }

    @Override // e11
    public final void L0(b6b b6bVar) {
        oo9 oo9Var = this.m1;
        oo9Var.setOverScrollMode(2);
        oo9Var.setOnItemClickListener(new t(this, (byte) 29));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        oo9Var.setItemAnimator(lh3Var);
    }

    public final void U0() {
        qp7 qp7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            qp7Var = this.S1;
            int size = qp7Var.h.size();
            eVar = this.q1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) qp7Var.h.get(i)).longValue();
            if (longValue < 0 && zn4.r0(eVar.getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().n1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new wm4(qp7Var, null));
            return;
        }
        f0d f0dVar = new f0d();
        a4c a4cVar = new a4c();
        f0dVar.chatlist = a4cVar;
        a4cVar.filter_id = qp7Var.a;
        f0dVar.peers = arrayList;
        f0dVar.title = "";
        eVar.getConnectionsManager().sendRequest(f0dVar, new sg(this, (byte) 26));
    }

    public final CharSequence V0(x8b x8bVar) {
        Object obj;
        qp7 qp7Var = this.S1;
        if (qp7Var != null) {
            Paint.FontMetricsInt fontMetricsInt = x8bVar == null ? null : x8bVar.getPaint().getFontMetricsInt();
            obj = vh7.O5(p24.m(new SpannableStringBuilder(qp7Var.b), fontMetricsInt, false, null, 0), qp7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return qo6.V(null, null, 2131750561, obj);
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
        rn4 rn4Var = new rn4(0, false);
        rn4Var.d = null;
        arrayList2.add(rn4Var);
        ArrayList arrayList3 = this.T1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(rn4.d(null));
            arrayList2.add(new rn4(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                rn4 rn4Var2 = new rn4(7, false);
                rn4Var2.m = tL_exportedChatlistInvite;
                arrayList2.add(rn4Var2);
            }
        }
        mn4 mn4Var = this.V1;
        if (mn4Var != null) {
            if (z) {
                mn4Var.E(arrayList, arrayList2);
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
            if (this.I0 != this.R1 || (v0 = ord.v0(null, ord.b5, false)) == this.I0) {
                return;
            }
            E(v0);
            this.R1 = this.I0;
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
