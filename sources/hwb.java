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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hwb extends f {
    public final /* synthetic */ byte s3 = 1;
    public final /* synthetic */ Object t3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.t3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void J1(rvb rvbVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.s3) {
            case 0:
                f0 f0Var = ((f0) this.t3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((rvbVar.G == null || rvbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (rvbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, fg6.M0(2131750816, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = rvbVar.G;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = fg6.M0(2131745132, "ShareFile");
                            String M02 = fg6.M0(2131750816, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = rvbVar.G;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? fg6.M0(2131751293, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = rvbVar.G;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : fg6.M0(2131743740, "ThemeSetUrl"), z2 ? fg6.M0(2131751556, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        ci ciVar = new ci((Object) f0Var, (Object) rvbVar, (byte) 14);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.Q = charSequenceArr;
                        wdVar.R = iArr;
                        wdVar.N = ciVar;
                        themeActivity.showDialog(wdVar);
                        if (z) {
                            wdVar.o(wdVar.L0.size() - 1, svb.x0(null, svb.q7, false), svb.x0(null, svb.p7, false));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.ui.Cells.f
    public final void K1() {
        byte b = this.s3;
        Object obj = this.t3;
        switch (b) {
            case 0:
                ((f0) obj).e.F0(false);
                break;
            default:
                ((qy0) ((in6) obj).a).w0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, in6 in6Var) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.t3 = in6Var;
    }
}
