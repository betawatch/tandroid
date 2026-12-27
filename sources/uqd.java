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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uqd extends f {
    public final /* synthetic */ byte u3 = 1;
    public final /* synthetic */ Object v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uqd(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.v3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void L1(eqd eqdVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.u3) {
            case 0:
                f0 f0Var = ((f0) this.v3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((eqdVar.J == null || eqdVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (eqdVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, oo6.M0(2131750781, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = eqdVar.J;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = oo6.M0(2131745015, "ShareFile");
                            String M02 = oo6.M0(2131750781, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = eqdVar.J;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? oo6.M0(2131751258, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = eqdVar.J;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : oo6.M0(2131743594, "ThemeSetUrl"), z2 ? oo6.M0(2131751521, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        ij ijVar = new ij((Object) f0Var, (Object) eqdVar, (byte) 15);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.T = charSequenceArr;
                        dfVar.U = iArr;
                        dfVar.Q = ijVar;
                        themeActivity.showDialog(dfVar);
                        if (z) {
                            dfVar.m(dfVar.O0.size() - 1, fqd.v0(null, fqd.k7, false), fqd.v0(null, fqd.j7, false));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.ui.Cells.f
    public final void M1() {
        byte b = this.u3;
        Object obj = this.v3;
        switch (b) {
            case 0:
                ((f0) obj).e.O0(false);
                break;
            default:
                ((d01) ((xef) obj).b).z0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uqd(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, xef xefVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.v3 = xefVar;
    }
}
