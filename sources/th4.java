// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class th4 extends mz0 {
    public int O1;
    public final gg7 P1;
    public final ArrayList Q1;
    public final FrameLayout R1;
    public sh4 S1;
    public final TextView T1;
    public final ArrayList U1;
    public final ArrayList V1;

    public th4(e eVar, gg7 gg7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.Q1 = arrayList2;
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.P1 = gg7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        X0(false);
        this.k1.setTitle(U0(null));
        H(wtb.w0(null, wtb.h5, false));
        this.O1 = this.F0;
        TextView textView = new TextView(getContext());
        this.T1 = textView;
        textView.setTextSize(1, 14.0f);
        uub.X(textView, wtb.Ji, null);
        textView.setTypeface(pl.o());
        textView.setBackground(otb.f(wtb.Fi, 8.0f));
        textView.setText(qf6.M0(2131750598, null));
        textView.setGravity(17);
        textView.setOnClickListener(new lj3(this, (byte) 11));
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.R1 = frameLayout;
        this.b.addView(frameLayout, sye.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        W0();
    }

    public static void V0(e eVar, gg7 gg7Var, yx3 yx3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = gg7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new eu0((Object) eVar, (Object) gg7Var, (Object) yx3Var, currentTimeMillis, (byte) 1));
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        sh4 sh4Var = new sh4(this);
        this.S1 = sh4Var;
        return sh4Var;
    }

    @Override // mz0
    public final CharSequence E0() {
        return U0(null);
    }

    @Override // mz0
    public final void K0(psa psaVar) {
        mc9 mc9Var = this.j1;
        mc9Var.setOverScrollMode(2);
        mc9Var.setOnItemClickListener(new u(this, (byte) 28));
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        mc9Var.setItemAnimator(zd3Var);
    }

    public final void T0() {
        gg7 gg7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            gg7Var = this.P1;
            int size = gg7Var.h.size();
            eVar = this.n1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) gg7Var.h.get(i)).longValue();
            if (longValue < 0 && hi4.j0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().j1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new dh4(gg7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = gg7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new gf(this, (byte) 27));
    }

    public final CharSequence U0(lva lvaVar) {
        Object obj;
        gg7 gg7Var = this.P1;
        if (gg7Var != null) {
            Paint.FontMetricsInt fontMetricsInt = lvaVar == null ? null : lvaVar.getPaint().getFontMetricsInt();
            obj = u87.C5(tx3.m(new SpannableStringBuilder(gg7Var.b), fontMetricsInt, false, null, 0), gg7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return qf6.V(null, null, 2131750595, obj);
    }

    public final void W0() {
        ArrayList arrayList = this.Q1;
        this.T1.setVisibility(arrayList.isEmpty() ? 0 : 8);
        this.j1.setPadding(pl.M(6.0f), 0, pl.M(6.0f), arrayList.isEmpty() ? pl.M(68.0f) : 0);
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.U1;
        arrayList.clear();
        ArrayList arrayList2 = this.V1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        xh4 xh4Var = new xh4(0, false);
        xh4Var.d = null;
        arrayList2.add(xh4Var);
        ArrayList arrayList3 = this.Q1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(xh4.d(null));
            arrayList2.add(new xh4(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                xh4 xh4Var2 = new xh4(7, false);
                xh4Var2.m = tL_exportedChatlistInvite;
                arrayList2.add(xh4Var2);
            }
        }
        sh4 sh4Var = this.S1;
        if (sh4Var != null) {
            if (z) {
                sh4Var.E(arrayList, arrayList2);
            } else {
                this.j1.getAdapter().f();
            }
        }
    }

    @Override // ly0
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.F0 != this.O1 || (w0 = wtb.w0(null, wtb.h5, false)) == this.F0) {
                return;
            }
            H(w0);
            this.O1 = this.F0;
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
