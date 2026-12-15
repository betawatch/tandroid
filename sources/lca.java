// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class lca extends i9 {
    public final /* synthetic */ mca c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lca(mca mcaVar, Context context, s83 s83Var) {
        super(context, s83Var, false);
        this.c = mcaVar;
    }

    @Override // i9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(hp2.f(0.18f, -16777216, -1));
        mca mcaVar = this.c;
        uca ucaVar = mcaVar.y;
        tca tcaVar = ucaVar.F;
        final byte b2 = 0;
        boolean z = tcaVar != null && tcaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : ucaVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, fi6.M0(z ? 2131744923 : 2131744924, null), false, ucaVar.s);
        if (!ucaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: kca
            public final /* synthetic */ lca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                lca lcaVar = this.b;
                switch (b3) {
                    case 0:
                        uca ucaVar2 = lcaVar.c.y;
                        ica icaVar = ucaVar2.P;
                        if (!icaVar.a) {
                            ica icaVar2 = ucaVar2.N;
                            if (icaVar2 != null) {
                                icaVar.a = true;
                                icaVar2.a = true;
                            } else {
                                icaVar.a = true;
                            }
                            ucaVar2.g(true);
                            ucaVar2.e();
                            ucaVar2.O.a(ucaVar2);
                        }
                        lca lcaVar2 = ucaVar2.f;
                        if (lcaVar2 != null) {
                            lcaVar2.a();
                            break;
                        }
                        break;
                    default:
                        uca ucaVar3 = lcaVar.c.y;
                        ica icaVar3 = ucaVar3.P;
                        if (icaVar3.a) {
                            ica icaVar4 = ucaVar3.N;
                            if (icaVar4 != null) {
                                icaVar3.a = false;
                                icaVar4.a = false;
                            } else {
                                icaVar3.a = false;
                            }
                            ucaVar3.g(true);
                            ucaVar3.e();
                            ucaVar3.O.a(ucaVar3);
                        }
                        lca lcaVar3 = ucaVar3.f;
                        if (lcaVar3 != null) {
                            lcaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !ucaVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, fi6.M0(2131744922, null), false, ucaVar.s);
        if (ucaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: kca
            public final /* synthetic */ lca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                lca lcaVar = this.b;
                switch (b3) {
                    case 0:
                        uca ucaVar2 = lcaVar.c.y;
                        ica icaVar = ucaVar2.P;
                        if (!icaVar.a) {
                            ica icaVar2 = ucaVar2.N;
                            if (icaVar2 != null) {
                                icaVar.a = true;
                                icaVar2.a = true;
                            } else {
                                icaVar.a = true;
                            }
                            ucaVar2.g(true);
                            ucaVar2.e();
                            ucaVar2.O.a(ucaVar2);
                        }
                        lca lcaVar2 = ucaVar2.f;
                        if (lcaVar2 != null) {
                            lcaVar2.a();
                            break;
                        }
                        break;
                    default:
                        uca ucaVar3 = lcaVar.c.y;
                        ica icaVar3 = ucaVar3.P;
                        if (icaVar3.a) {
                            ica icaVar4 = ucaVar3.N;
                            if (icaVar4 != null) {
                                icaVar3.a = false;
                                icaVar4.a = false;
                            } else {
                                icaVar3.a = false;
                            }
                            ucaVar3.g(true);
                            ucaVar3.e();
                            ucaVar3.O.a(ucaVar3);
                        }
                        lca lcaVar3 = ucaVar3.f;
                        if (lcaVar3 != null) {
                            lcaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(vxb.B8, ucaVar.s, mcaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, x2f.o(-1, 8));
        String M0 = fi6.M0(z ? 2131744059 : 2131744002, null);
        s83 s83Var = ucaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        xyb.X(textView, vxb.d5, s83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, x2f.o(-1, -2));
    }
}
