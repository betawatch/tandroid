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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rtb extends f {
    public final /* synthetic */ byte r3 = 1;
    public final /* synthetic */ Object s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rtb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.s3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void I1(btb btbVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.r3) {
            case 0:
                f0 f0Var = ((f0) this.s3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((btbVar.G == null || btbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (btbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, ve6.M0(2131750815, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = btbVar.G;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = ve6.M0(2131745179, "ShareFile");
                            String M02 = ve6.M0(2131750815, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = btbVar.G;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? ve6.M0(2131751292, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = btbVar.G;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : ve6.M0(2131743790, "ThemeSetUrl"), z2 ? ve6.M0(2131751555, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        nh nhVar = new nh((Object) f0Var, (Object) btbVar, (byte) 14);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.Q = charSequenceArr;
                        hdVar.R = iArr;
                        hdVar.N = nhVar;
                        themeActivity.showDialog(hdVar);
                        if (z) {
                            hdVar.l(hdVar.O0.size() - 1, ctb.w0(null, ctb.q7, false), ctb.w0(null, ctb.p7, false));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.ui.Cells.f
    public final void J1() {
        byte b = this.r3;
        Object obj = this.s3;
        switch (b) {
            case 0:
                ((f0) obj).e.E0(false);
                break;
            default:
                ((yx0) ((red) obj).a).w0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rtb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, red redVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.s3 = redVar;
    }
}
