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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a9c extends f {
    public final /* synthetic */ byte u3 = 1;
    public final /* synthetic */ Object v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9c(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.v3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void K1(k8c k8cVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.u3) {
            case 0:
                f0 f0Var = ((f0) this.v3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((k8cVar.J == null || k8cVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (k8cVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, xo6.M0(2131750781, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = k8cVar.J;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = xo6.M0(2131745012, "ShareFile");
                            String M02 = xo6.M0(2131750781, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = k8cVar.J;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? xo6.M0(2131751258, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = k8cVar.J;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : xo6.M0(2131743591, "ThemeSetUrl"), z2 ? xo6.M0(2131751521, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        jj jjVar = new jj((Object) f0Var, (Object) k8cVar, (byte) 15);
                        ef efVar = alertDialog$Builder.a;
                        efVar.T = charSequenceArr;
                        efVar.U = iArr;
                        efVar.Q = jjVar;
                        themeActivity.showDialog(efVar);
                        if (z) {
                            efVar.m(efVar.O0.size() - 1, l8c.v0(null, l8c.k7, false), l8c.v0(null, l8c.j7, false));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.ui.Cells.f
    public final void L1() {
        byte b = this.u3;
        Object obj = this.v3;
        switch (b) {
            case 0:
                ((f0) obj).e.O0(false);
                break;
            default:
                ((i01) ((fxd) obj).b).z0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9c(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, fxd fxdVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.v3 = fxdVar;
    }
}
