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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class awb extends f {
    public final /* synthetic */ byte r3 = 1;
    public final /* synthetic */ Object s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.s3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void I1(kvb kvbVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.r3) {
            case 0:
                f0 f0Var = ((f0) this.s3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((kvbVar.G == null || kvbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (kvbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, ag6.M0(2131750815, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = kvbVar.G;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = ag6.M0(2131745131, "ShareFile");
                            String M02 = ag6.M0(2131750815, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = kvbVar.G;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? ag6.M0(2131751292, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = kvbVar.G;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : ag6.M0(2131743739, "ThemeSetUrl"), z2 ? ag6.M0(2131751555, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        wh whVar = new wh((Object) f0Var, (Object) kvbVar, (byte) 14);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.Q = charSequenceArr;
                        qdVar.R = iArr;
                        qdVar.N = whVar;
                        themeActivity.showDialog(qdVar);
                        if (z) {
                            qdVar.l(qdVar.O0.size() - 1, lvb.w0(null, lvb.q7, false), lvb.w0(null, lvb.p7, false));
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
                ((f0) obj).e.F0(false);
                break;
            default:
                ((ly0) ((ghd) obj).a).w0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, ghd ghdVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.s3 = ghdVar;
    }
}
