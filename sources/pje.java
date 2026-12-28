// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pje extends f {
    public final /* synthetic */ byte u3 = 1;
    public final /* synthetic */ Object v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pje(c0 c0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.v3 = c0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void L1(zie zieVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.u3) {
            case 0:
                c0 c0Var = ((c0) this.v3).e.a;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((zieVar.J == null || zieVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (zieVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, ki6.M0(2131750781, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = zieVar.J;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = ki6.M0(2131745015, "ShareFile");
                            String M02 = ki6.M0(2131750781, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = zieVar.J;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? ki6.M0(2131751258, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = zieVar.J;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : ki6.M0(2131743594, "ThemeSetUrl"), z2 ? ki6.M0(2131751521, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        zi ziVar = new zi((Object) c0Var, (Object) zieVar, (byte) 15);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.T = charSequenceArr;
                        zeVar.U = iArr;
                        zeVar.Q = ziVar;
                        themeActivity.showDialog(zeVar);
                        if (z) {
                            zeVar.m(zeVar.O0.size() - 1, aje.v0(null, aje.k7, false), aje.v0(null, aje.j7, false));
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
                ((dz0) ((i75) obj).b).z0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pje(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, i75 i75Var) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.v3 = i75Var;
    }
}
