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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nme extends f {
    public final /* synthetic */ byte u3 = 1;
    public final /* synthetic */ Object v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nme(c0 c0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.v3 = c0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void L1(xle xleVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.u3) {
            case 0:
                c0 c0Var = ((c0) this.v3).e.a;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((xleVar.J == null || xleVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (xleVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, fj6.M0(2131750781, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = xleVar.J;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = fj6.M0(2131744982, "ShareFile");
                            String M02 = fj6.M0(2131750781, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = xleVar.J;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? fj6.M0(2131751258, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = xleVar.J;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : fj6.M0(2131743560, "ThemeSetUrl"), z2 ? fj6.M0(2131751521, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        zi ziVar = new zi((Object) c0Var, (Object) xleVar, (byte) 15);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.T = charSequenceArr;
                        zeVar.U = iArr;
                        zeVar.Q = ziVar;
                        themeActivity.showDialog(zeVar);
                        if (z) {
                            zeVar.m(zeVar.O0.size() - 1, yle.v0(null, yle.k7, false), yle.v0(null, yle.j7, false));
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
                ((dz0) ((j75) obj).b).z0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nme(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, j75 j75Var) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.v3 = j75Var;
    }
}
