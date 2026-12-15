// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class pca extends i9 {
    public final /* synthetic */ qca c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pca(qca qcaVar, Context context, s83 s83Var) {
        super(context, s83Var, false);
        this.c = qcaVar;
    }

    @Override // i9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(hp2.f(0.18f, -16777216, -1));
        qca qcaVar = this.c;
        yca ycaVar = qcaVar.y;
        xca xcaVar = ycaVar.F;
        final byte b2 = 0;
        boolean z = xcaVar != null && xcaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : ycaVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, ii6.M0(z ? 2131744923 : 2131744924, null), false, ycaVar.s);
        if (!ycaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: oca
            public final /* synthetic */ pca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                pca pcaVar = this.b;
                switch (b3) {
                    case 0:
                        yca ycaVar2 = pcaVar.c.y;
                        mca mcaVar = ycaVar2.P;
                        if (!mcaVar.a) {
                            mca mcaVar2 = ycaVar2.N;
                            if (mcaVar2 != null) {
                                mcaVar.a = true;
                                mcaVar2.a = true;
                            } else {
                                mcaVar.a = true;
                            }
                            ycaVar2.g(true);
                            ycaVar2.e();
                            ycaVar2.O.a(ycaVar2);
                        }
                        pca pcaVar2 = ycaVar2.f;
                        if (pcaVar2 != null) {
                            pcaVar2.a();
                            break;
                        }
                        break;
                    default:
                        yca ycaVar3 = pcaVar.c.y;
                        mca mcaVar3 = ycaVar3.P;
                        if (mcaVar3.a) {
                            mca mcaVar4 = ycaVar3.N;
                            if (mcaVar4 != null) {
                                mcaVar3.a = false;
                                mcaVar4.a = false;
                            } else {
                                mcaVar3.a = false;
                            }
                            ycaVar3.g(true);
                            ycaVar3.e();
                            ycaVar3.O.a(ycaVar3);
                        }
                        pca pcaVar3 = ycaVar3.f;
                        if (pcaVar3 != null) {
                            pcaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !ycaVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, ii6.M0(2131744922, null), false, ycaVar.s);
        if (ycaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: oca
            public final /* synthetic */ pca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                pca pcaVar = this.b;
                switch (b3) {
                    case 0:
                        yca ycaVar2 = pcaVar.c.y;
                        mca mcaVar = ycaVar2.P;
                        if (!mcaVar.a) {
                            mca mcaVar2 = ycaVar2.N;
                            if (mcaVar2 != null) {
                                mcaVar.a = true;
                                mcaVar2.a = true;
                            } else {
                                mcaVar.a = true;
                            }
                            ycaVar2.g(true);
                            ycaVar2.e();
                            ycaVar2.O.a(ycaVar2);
                        }
                        pca pcaVar2 = ycaVar2.f;
                        if (pcaVar2 != null) {
                            pcaVar2.a();
                            break;
                        }
                        break;
                    default:
                        yca ycaVar3 = pcaVar.c.y;
                        mca mcaVar3 = ycaVar3.P;
                        if (mcaVar3.a) {
                            mca mcaVar4 = ycaVar3.N;
                            if (mcaVar4 != null) {
                                mcaVar3.a = false;
                                mcaVar4.a = false;
                            } else {
                                mcaVar3.a = false;
                            }
                            ycaVar3.g(true);
                            ycaVar3.e();
                            ycaVar3.O.a(ycaVar3);
                        }
                        pca pcaVar3 = ycaVar3.f;
                        if (pcaVar3 != null) {
                            pcaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(eyb.B8, ycaVar.s, qcaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, j3f.o(-1, 8));
        String M0 = ii6.M0(z ? 2131744059 : 2131744002, null);
        s83 s83Var = ycaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        gzb.X(textView, eyb.d5, s83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, j3f.o(-1, -2));
    }
}
