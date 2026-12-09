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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cxb extends f {
    public final /* synthetic */ byte s3 = 1;
    public final /* synthetic */ Object t3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.t3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void J1(mwb mwbVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.s3) {
            case 0:
                f0 f0Var = ((f0) this.t3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((mwbVar.G == null || mwbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (mwbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, kh6.M0(2131750816, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = mwbVar.G;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = kh6.M0(2131745123, "ShareFile");
                            String M02 = kh6.M0(2131750816, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = mwbVar.G;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? kh6.M0(2131751293, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = mwbVar.G;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : kh6.M0(2131743731, "ThemeSetUrl"), z2 ? kh6.M0(2131751556, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        ii iiVar = new ii((Object) f0Var, (Object) mwbVar, (byte) 14);
                        de deVar = alertDialog$Builder.a;
                        deVar.Q = charSequenceArr;
                        deVar.R = iArr;
                        deVar.N = iiVar;
                        themeActivity.showDialog(deVar);
                        if (z) {
                            deVar.m(deVar.L0.size() - 1, nwb.x0(null, nwb.q7, false), nwb.x0(null, nwb.p7, false));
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
                ((f0) obj).e.F0(false);
                break;
            default:
                ((vy0) ((oo6) obj).a).w0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, oo6 oo6Var) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.t3 = oo6Var;
    }
}
