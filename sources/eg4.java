// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class eg4 extends nz0 {
    public int S1;
    public final ee7 T1;
    public final ArrayList U1;
    public final FrameLayout V1;
    public dg4 W1;
    public final TextView X1;
    public final ArrayList Y1;
    public final ArrayList Z1;

    public eg4(e eVar, ee7 ee7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.U1 = arrayList2;
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        this.T1 = ee7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        d1(false);
        this.o1.setTitle(a1(null));
        K(brb.w0(null, brb.h5, false));
        this.S1 = this.H0;
        TextView textView = new TextView(getContext());
        this.X1 = textView;
        textView.setTextSize(1, 14.0f);
        asb.X(textView, brb.Ji, null);
        textView.setTypeface(hm.o());
        textView.setBackground(sqb.f(brb.Fi, 8.0f));
        textView.setText(nd6.M0(2131750574, null));
        textView.setGravity(17);
        textView.setOnClickListener(new jg3(this, (byte) 12));
        FrameLayout.LayoutParams d = dve.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.u0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.V1 = frameLayout;
        this.b.addView(frameLayout, dve.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        c1();
    }

    public static void b1(e eVar, ee7 ee7Var, zw3 zw3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = ee7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new fu0((Object) eVar, (Object) ee7Var, (Object) zw3Var, currentTimeMillis, (byte) 1));
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        dg4 dg4Var = new dg4(this);
        this.W1 = dg4Var;
        return dg4Var;
    }

    @Override // nz0
    public final CharSequence K0() {
        return a1(null);
    }

    @Override // nz0
    public final void Q0(rpa rpaVar) {
        u99 u99Var = this.n1;
        u99Var.setOverScrollMode(2);
        u99Var.setOnItemClickListener(new u(this, (byte) 29));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        u99Var.setItemAnimator(hd3Var);
    }

    public final void Z0() {
        ee7 ee7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ee7Var = this.T1;
            int size = ee7Var.h.size();
            eVar = this.r1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) ee7Var.h.get(i)).longValue();
            if (longValue < 0 && rg4.j0(eVar.getMessagesController().N0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().k1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new nf4(ee7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = ee7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new zf(this, (byte) 27));
    }

    public final CharSequence a1(osa osaVar) {
        Object obj;
        ee7 ee7Var = this.T1;
        if (ee7Var != null) {
            Paint.FontMetricsInt fontMetricsInt = osaVar == null ? null : osaVar.getPaint().getFontMetricsInt();
            obj = s67.A5(uw3.m(new SpannableStringBuilder(ee7Var.b), fontMetricsInt, false, null, 0), ee7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return nd6.V(null, null, 2131750571, obj);
    }

    public final void c1() {
        ArrayList arrayList = this.U1;
        this.X1.setVisibility(arrayList.isEmpty() ? 0 : 8);
        this.n1.setPadding(hm.L(6.0f), 0, hm.L(6.0f), arrayList.isEmpty() ? hm.L(68.0f) : 0);
    }

    public final void d1(boolean z) {
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ig4 ig4Var = new ig4(0, false);
        ig4Var.d = null;
        arrayList2.add(ig4Var);
        ArrayList arrayList3 = this.U1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(ig4.d(null));
            arrayList2.add(new ig4(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                ig4 ig4Var2 = new ig4(7, false);
                ig4Var2.m = tL_exportedChatlistInvite;
                arrayList2.add(ig4Var2);
            }
        }
        dg4 dg4Var = this.W1;
        if (dg4Var != null) {
            if (z) {
                dg4Var.E(arrayList, arrayList2);
            } else {
                this.n1.getAdapter().f();
            }
        }
    }

    @Override // my0
    public final void q0() {
        int w0;
        super.q0();
        try {
            if (this.H0 != this.S1 || (w0 = brb.w0(null, brb.h5, false)) == this.H0) {
                return;
            }
            K(w0);
            this.S1 = this.H0;
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
