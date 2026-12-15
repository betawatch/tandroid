// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kyb extends f {
    public final /* synthetic */ byte s3 = 1;
    public final /* synthetic */ Object t3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kyb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.t3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void J1(uxb uxbVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.s3) {
            case 0:
                f0 f0Var = ((f0) this.t3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((uxbVar.G == null || uxbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (uxbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, fi6.M0(2131750817, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = uxbVar.G;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = fi6.M0(2131745093, "ShareFile");
                            String M02 = fi6.M0(2131750817, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = uxbVar.G;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? fi6.M0(2131751294, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = uxbVar.G;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : fi6.M0(2131743701, "ThemeSetUrl"), z2 ? fi6.M0(2131751557, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        ii iiVar = new ii((Object) f0Var, (Object) uxbVar, (byte) 14);
                        de deVar = alertDialog$Builder.a;
                        deVar.Q = charSequenceArr;
                        deVar.R = iArr;
                        deVar.N = iiVar;
                        themeActivity.showDialog(deVar);
                        if (z) {
                            deVar.m(deVar.L0.size() - 1, vxb.v0(null, vxb.k7, false), vxb.v0(null, vxb.j7, false));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.ui.Cells.f
    public final void K1() {
        byte b = this.s3;
        Object obj = this.t3;
        switch (b) {
            case 0:
                ((f0) obj).e.H0(false);
                break;
            default:
                ((vy0) ((rjd) obj).a).w0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kyb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, rjd rjdVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.t3 = rjdVar;
    }
}
