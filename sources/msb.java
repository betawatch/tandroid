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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class msb extends f {
    public final /* synthetic */ byte r3 = 1;
    public final /* synthetic */ Object s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public msb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.s3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void F1(wrb wrbVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.r3) {
            case 0:
                f0 f0Var = ((f0) this.s3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((wrbVar.G == null || wrbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (wrbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, xd6.M0(2131750815, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = wrbVar.G;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = xd6.M0(2131745179, "ShareFile");
                            String M02 = xd6.M0(2131750815, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = wrbVar.G;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? xd6.M0(2131751292, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = wrbVar.G;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : xd6.M0(2131743790, "ThemeSetUrl"), z2 ? xd6.M0(2131751555, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        oh ohVar = new oh((Object) f0Var, (Object) wrbVar, (byte) 14);
                        id idVar = alertDialog$Builder.a;
                        idVar.Q = charSequenceArr;
                        idVar.R = iArr;
                        idVar.N = ohVar;
                        themeActivity.showDialog(idVar);
                        if (z) {
                            idVar.l(idVar.O0.size() - 1, xrb.w0(null, xrb.q7, false), xrb.w0(null, xrb.p7, false));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.ui.Cells.f
    public final void G1() {
        byte b = this.r3;
        Object obj = this.s3;
        switch (b) {
            case 0:
                ((f0) obj).e.E0(false);
                break;
            default:
                ((nx0) ((pdd) obj).b).y0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public msb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, pdd pddVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.s3 = pddVar;
    }
}
