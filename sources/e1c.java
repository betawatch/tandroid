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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class e1c extends f {
    public final /* synthetic */ byte r3 = 1;
    public final /* synthetic */ Object s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1c(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.s3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void K1(o0c o0cVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.r3) {
            case 0:
                f0 f0Var = ((f0) this.s3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((o0cVar.G == null || o0cVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (o0cVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, wi6.M0(2131750814, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = o0cVar.G;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = wi6.M0(2131745043, "ShareFile");
                            String M02 = wi6.M0(2131750814, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = o0cVar.G;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? wi6.M0(2131751291, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = o0cVar.G;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : wi6.M0(2131743622, "ThemeSetUrl"), z2 ? wi6.M0(2131751554, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        ii iiVar = new ii((Object) f0Var, (Object) o0cVar, (byte) 15);
                        de deVar = alertDialog$Builder.a;
                        deVar.Q = charSequenceArr;
                        deVar.R = iArr;
                        deVar.N = iiVar;
                        themeActivity.showDialog(deVar);
                        if (z) {
                            deVar.m(deVar.L0.size() - 1, p0c.v0(null, p0c.k7, false), p0c.v0(null, p0c.j7, false));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.ui.Cells.f
    public final void L1() {
        byte b = this.r3;
        Object obj = this.s3;
        switch (b) {
            case 0:
                ((f0) obj).e.H0(false);
                break;
            default:
                ((ry0) ((mnd) obj).b).w0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1c(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, mnd mndVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.s3 = mndVar;
    }
}
