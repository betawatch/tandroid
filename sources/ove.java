// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ove extends f {
    public final /* synthetic */ byte u3 = 1;
    public final /* synthetic */ Object v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ove(c0 c0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.v3 = c0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void L1(zue zueVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.u3) {
            case 0:
                c0 c0Var = ((c0) this.v3).e.a;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((zueVar.J == null || zueVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (zueVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, rf6.M0(2131750781, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            c1d c1dVar = zueVar.J;
                            boolean z2 = c1dVar == null || !c1dVar.isDefault;
                            String M0 = rf6.M0(2131744982, "ShareFile");
                            String M02 = rf6.M0(2131750781, "ExportTheme");
                            c1d c1dVar2 = zueVar.J;
                            String M03 = (c1dVar2 == null || (!c1dVar2.isDefault && c1dVar2.creator)) ? rf6.M0(2131751258, "Edit") : null;
                            c1d c1dVar3 = zueVar.J;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (c1dVar3 == null || !c1dVar3.creator) ? null : rf6.M0(2131743558, "ThemeSetUrl"), z2 ? rf6.M0(2131751521, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        cj cjVar = new cj((Object) c0Var, (Object) zueVar, (byte) 15);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.T = charSequenceArr;
                        bfVar.U = iArr;
                        bfVar.Q = cjVar;
                        themeActivity.showDialog(bfVar);
                        if (z) {
                            bfVar.m(bfVar.O0.size() - 1, ave.v0(null, ave.k7, false), ave.v0(null, ave.j7, false));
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
                ((sy0) ((jt2) obj).b).z0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ove(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, jt2 jt2Var) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.v3 = jt2Var;
    }
}
