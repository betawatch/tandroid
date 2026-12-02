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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mub extends f {
    public final /* synthetic */ byte r3 = 1;
    public final /* synthetic */ Object s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mub(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.s3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void J1(wtb wtbVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.r3) {
            case 0:
                f0 f0Var = ((f0) this.s3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((wtbVar.G == null || wtbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (wtbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, pf6.M0(2131750815, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = wtbVar.G;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = pf6.M0(2131745174, "ShareFile");
                            String M02 = pf6.M0(2131750815, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = wtbVar.G;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? pf6.M0(2131751292, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = wtbVar.G;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : pf6.M0(2131743784, "ThemeSetUrl"), z2 ? pf6.M0(2131751555, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        vh vhVar = new vh((Object) f0Var, (Object) wtbVar, (byte) 14);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.Q = charSequenceArr;
                        pdVar.R = iArr;
                        pdVar.N = vhVar;
                        themeActivity.showDialog(pdVar);
                        if (z) {
                            pdVar.l(pdVar.O0.size() - 1, xtb.w0(null, xtb.q7, false), xtb.w0(null, xtb.p7, false));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.ui.Cells.f
    public final void K1() {
        byte b = this.r3;
        Object obj = this.s3;
        switch (b) {
            case 0:
                ((f0) obj).e.F0(false);
                break;
            default:
                ((ky0) ((sfd) obj).a).w0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mub(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, sfd sfdVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.s3 = sfdVar;
    }
}
