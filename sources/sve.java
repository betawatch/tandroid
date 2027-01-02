// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sve extends f {
    public final /* synthetic */ byte u3 = 1;
    public final /* synthetic */ Object v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sve(c0 c0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.v3 = c0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void L1(dve dveVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.u3) {
            case 0:
                c0 c0Var = ((c0) this.v3).e.a;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((dveVar.J == null || dveVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (dveVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, md6.M0(2131750781, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            i1d i1dVar = dveVar.J;
                            boolean z2 = i1dVar == null || !i1dVar.isDefault;
                            String M0 = md6.M0(2131744982, "ShareFile");
                            String M02 = md6.M0(2131750781, "ExportTheme");
                            i1d i1dVar2 = dveVar.J;
                            String M03 = (i1dVar2 == null || (!i1dVar2.isDefault && i1dVar2.creator)) ? md6.M0(2131751258, "Edit") : null;
                            i1d i1dVar3 = dveVar.J;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (i1dVar3 == null || !i1dVar3.creator) ? null : md6.M0(2131743496, "ThemeSetUrl"), z2 ? md6.M0(2131751521, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        bj bjVar = new bj((Object) c0Var, (Object) dveVar, (byte) 15);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.T = charSequenceArr;
                        bfVar.U = iArr;
                        bfVar.Q = bjVar;
                        themeActivity.showDialog(bfVar);
                        if (z) {
                            bfVar.m(bfVar.O0.size() - 1, eve.v0(null, eve.k7, false), eve.v0(null, eve.j7, false));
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
                ((c0) obj).e.O0(false);
                break;
            default:
                ((ny0) ((t25) obj).a).z0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sve(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, t25 t25Var) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.v3 = t25Var;
    }
}
