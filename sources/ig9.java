// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ig9 extends yx0 {
    public static final /* synthetic */ int r1 = 0;
    public final vr1 h1;
    public final Paint i1;
    public int j1;
    public final boolean k1;
    public final boolean l1;
    public final boolean m1;
    public final ArrayList n1;
    public final byte[] o1;
    public final long p1;
    public dg9 q1;

    public ig9(boolean z, Context context, ysb ysbVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, ysbVar, context, true);
        Paint paint = new Paint(1);
        this.i1 = paint;
        this.k1 = z;
        this.n1 = arrayList;
        this.l1 = z2;
        this.m1 = z3;
        this.o1 = bArr;
        this.p1 = j;
        int i = ctb.h5;
        paint.setColor(ctb.v0(i, ysbVar));
        I(i);
        this.j1 = this.F0;
        this.O0 = true;
        this.P0 = true;
        this.b = new cg9(this, context);
        vr1 vr1Var = new vr1((byte) 7, context, this);
        this.h1 = vr1Var;
        int i2 = this.s0;
        vr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(vr1Var, uxe.e(-1, -1, nr7.D1));
        vr1Var.setAdapter(new mn0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                D0(null);
            } else {
                E0(null);
            }
        }
    }

    public static void A0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        y0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void B0(ov1 ov1Var, a87 a87Var) {
        int currentAccount = ov1Var.getCurrentAccount();
        Activity parentActivity = ov1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        y0(currentAccount, parentActivity, a87.B0(a87Var.k), false, a87.c3(a87Var.k), new ArrayList(Collections.singleton(Integer.valueOf(a87.c3(a87Var.k) ? a87Var.P0() : a87Var.e1()))), p31.b0(ov1Var), ov1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void C0(ov1 ov1Var, a87 a87Var, ysb ysbVar) {
        if (ov1Var != null) {
            int currentAccount = ov1Var.getCurrentAccount();
            Activity parentActivity = ov1Var.getParentActivity();
            long a = ov1Var.a();
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = a87Var.R0;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new js0(parentActivity, ysbVar, a, bArr, ov1Var, a87Var, currentAccount));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void y0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final p31 p31Var, final ysb ysbVar, byte[] bArr, String str, final shc shcVar) {
        TLRPC.TL_messages_report tL_messages_report;
        if (context != null) {
            byte b = 0;
            final boolean[] zArr = {false};
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = fg7.s1(i).j1(j);
                tL_stories_report.id.addAll(arrayList);
                tL_stories_report.option = bArr;
                tL_stories_report.message = TextUtils.isEmpty(str) ? "" : str;
                tL_messages_report = tL_stories_report;
            } else if (z2) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = fg7.s1(i).j1(j);
                if (!arrayList.isEmpty()) {
                    tL_reportMessage.id = ((Integer) arrayList.get(0)).intValue();
                }
                tL_reportMessage.message = TextUtils.isEmpty(str) ? "" : str;
                tL_reportMessage.option = bArr;
                tL_messages_report = tL_reportMessage;
            } else {
                TLRPC.TL_messages_report tL_messages_report2 = new TLRPC.TL_messages_report();
                tL_messages_report2.peer = fg7.s1(i).j1(j);
                tL_messages_report2.id.addAll(arrayList);
                tL_messages_report2.option = bArr;
                tL_messages_report2.message = TextUtils.isEmpty(str) ? "" : str;
                tL_messages_report = tL_messages_report2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_report, new hc(b), new lhc() { // from class: ag9
                @Override // lhc
                public final void a(Object obj, Object obj2) {
                    TLRPC.ReportResult reportResult = (TLRPC.ReportResult) obj;
                    boolean z3 = reportResult instanceof TLRPC.TL_reportResultChooseOption;
                    boolean[] zArr2 = zArr;
                    shc shcVar2 = shcVar;
                    if (!z3 && !(reportResult instanceof TLRPC.TL_reportResultAddComment)) {
                        gl.e3(new wf9((byte) 1, shcVar2, zArr2), 200L);
                        return;
                    }
                    ig9 ig9Var = new ig9(false, context, ysbVar, j, z, z2, arrayList, null);
                    if (z3) {
                        ig9Var.E0((TLRPC.TL_reportResultChooseOption) reportResult);
                    } else if (reportResult instanceof TLRPC.TL_reportResultAddComment) {
                        TLRPC.TL_reportResultAddComment tL_reportResultAddComment = (TLRPC.TL_reportResultAddComment) reportResult;
                        View[] viewPages = ig9Var.h1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof hg9) {
                            ((hg9) view).a(0);
                            ig9Var.b.post(new f49(viewPages, tL_reportResultAddComment, (byte) 16));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof hg9) {
                            ((hg9) view2).a(1);
                        }
                    }
                    ig9Var.q1 = new vn3(zArr2, shcVar2, p31Var, (byte) 27);
                    ig9Var.n(new wf9((byte) 0, shcVar2, zArr2));
                    ig9Var.show();
                }
            });
        }
    }

    public static void z0(int i, Context context, p31 p31Var, long j) {
        y0(i, context, j, false, false, new ArrayList(), p31Var, null, new byte[0], null, null);
    }

    @Override // yx0
    public final boolean A() {
        if (this.h1.getCurrentView() instanceof hg9) {
            return !((hg9) r2).f.canScrollVertically(-1);
        }
        return true;
    }

    public final void D0(TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption) {
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof hg9) {
            ((hg9) view).a(0);
            this.b.post(new f49(viewPages, tL_channels_sponsoredMessageReportResultChooseOption, (byte) 15));
        }
        View view2 = viewPages[1];
        if (view2 instanceof hg9) {
            ((hg9) view2).a(1);
        }
    }

    public final void E0(TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption) {
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof hg9) {
            ((hg9) view).a(0);
            this.b.post(new f49(viewPages, tL_reportResultChooseOption, (byte) 14));
        }
        View view2 = viewPages[1];
        if (view2 instanceof hg9) {
            ((hg9) view2).a(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0(CharSequence charSequence, byte[] bArr, String str) {
        TLRPC.TL_messages_report tL_messages_report;
        if (this.k1) {
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            tL_messages_reportSponsoredMessage.random_id = this.o1;
            tL_messages_reportSponsoredMessage.option = bArr;
            tL_messages_report = tL_messages_reportSponsoredMessage;
        } else {
            boolean z = this.l1;
            long j = this.p1;
            ArrayList arrayList = this.n1;
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = fg7.s1(this.a).j1(j);
                if (arrayList != null) {
                    tL_stories_report.id.addAll(arrayList);
                }
                tL_stories_report.message = str != null ? str : "";
                tL_stories_report.option = bArr;
                tL_messages_report = tL_stories_report;
            } else if (this.m1) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = fg7.s1(this.a).j1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    tL_reportMessage.id = ((Integer) arrayList.get(0)).intValue();
                }
                tL_reportMessage.message = str != null ? str : "";
                tL_reportMessage.option = bArr;
                tL_messages_report = tL_reportMessage;
            } else {
                TLRPC.TL_messages_report tL_messages_report2 = new TLRPC.TL_messages_report();
                tL_messages_report2.peer = fg7.s1(this.a).j1(j);
                if (arrayList != null) {
                    tL_messages_report2.id.addAll(arrayList);
                }
                tL_messages_report2.message = str != null ? str : "";
                tL_messages_report2.option = bArr;
                tL_messages_report = tL_messages_report2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_report, new mu0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 16));
    }

    @Override // yx0
    public final void l0() {
        int i;
        Paint paint = this.i1;
        super.l0();
        try {
            int v0 = ctb.v0(ctb.h5, this.H0);
            if (paint.getColor() != v0) {
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.E0 >= 0 || (i = this.F0) != this.j1 || v0 == i) {
                return;
            }
            this.F0 = v0;
            this.j1 = v0;
            t0(v0);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        gg9 gg9Var;
        vr1 vr1Var = this.h1;
        if ((vr1Var.getCurrentView() instanceof hg9) && (gg9Var = ((hg9) vr1Var.getCurrentView()).n) != null) {
            gl.u1(gg9Var);
        }
        if (vr1Var.getCurrentPosition() > 0) {
            vr1Var.E(vr1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    public ig9(Context context, ysb ysbVar, long j, byte[] bArr) {
        this(true, context, ysbVar, j, false, false, null, bArr);
    }
}
