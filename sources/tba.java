// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class tba extends g9 {
    public final /* synthetic */ uba c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tba(uba ubaVar, Context context, x73 x73Var) {
        super(context, x73Var, false);
        this.c = ubaVar;
    }

    @Override // g9
    public final void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(ro2.f(0.18f, -16777216, -1));
        uba ubaVar = this.c;
        cca ccaVar = ubaVar.y;
        bca bcaVar = ccaVar.I;
        final byte b2 = 0;
        boolean z = bcaVar != null && bcaVar.f;
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : ccaVar.S.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, ki6.M0(z ? 2131744816 : 2131744817, null), false, ccaVar.s);
        if (!ccaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: sba
            public final /* synthetic */ tba b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                tba tbaVar = this.b;
                switch (b3) {
                    case 0:
                        cca ccaVar2 = tbaVar.c.y;
                        qba qbaVar = ccaVar2.S;
                        if (!qbaVar.a) {
                            qba qbaVar2 = ccaVar2.Q;
                            if (qbaVar2 != null) {
                                qbaVar.a = true;
                                qbaVar2.a = true;
                            } else {
                                qbaVar.a = true;
                            }
                            ccaVar2.g(true);
                            ccaVar2.e();
                            ccaVar2.R.a(ccaVar2);
                        }
                        tba tbaVar2 = ccaVar2.f;
                        if (tbaVar2 != null) {
                            tbaVar2.a();
                            break;
                        }
                        break;
                    default:
                        cca ccaVar3 = tbaVar.c.y;
                        qba qbaVar3 = ccaVar3.S;
                        if (qbaVar3.a) {
                            qba qbaVar4 = ccaVar3.Q;
                            if (qbaVar4 != null) {
                                qbaVar3.a = false;
                                qbaVar4.a = false;
                            } else {
                                qbaVar3.a = false;
                            }
                            ccaVar3.g(true);
                            ccaVar3.e();
                            ccaVar3.R.a(ccaVar3);
                        }
                        tba tbaVar3 = ccaVar3.f;
                        if (tbaVar3 != null) {
                            tbaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !ccaVar.S.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, ki6.M0(2131744815, null), false, ccaVar.s);
        if (ccaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: sba
            public final /* synthetic */ tba b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                tba tbaVar = this.b;
                switch (b3) {
                    case 0:
                        cca ccaVar2 = tbaVar.c.y;
                        qba qbaVar = ccaVar2.S;
                        if (!qbaVar.a) {
                            qba qbaVar2 = ccaVar2.Q;
                            if (qbaVar2 != null) {
                                qbaVar.a = true;
                                qbaVar2.a = true;
                            } else {
                                qbaVar.a = true;
                            }
                            ccaVar2.g(true);
                            ccaVar2.e();
                            ccaVar2.R.a(ccaVar2);
                        }
                        tba tbaVar2 = ccaVar2.f;
                        if (tbaVar2 != null) {
                            tbaVar2.a();
                            break;
                        }
                        break;
                    default:
                        cca ccaVar3 = tbaVar.c.y;
                        qba qbaVar3 = ccaVar3.S;
                        if (qbaVar3.a) {
                            qba qbaVar4 = ccaVar3.Q;
                            if (qbaVar4 != null) {
                                qbaVar3.a = false;
                                qbaVar4.a = false;
                            } else {
                                qbaVar3.a = false;
                            }
                            ccaVar3.g(true);
                            ccaVar3.e();
                            ccaVar3.R.a(ccaVar3);
                        }
                        tba tbaVar3 = ccaVar3.f;
                        if (tbaVar3 != null) {
                            tbaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View j8Var = new j8(aje.B8, ccaVar.s, ubaVar.getContext());
        j8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, nqh.o(-1, 8));
        String M0 = ki6.M0(z ? 2131743952 : 2131743895, null);
        x73 x73Var = ccaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        cke.X(textView, aje.d5, x73Var);
        textView.setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(nm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, nqh.o(-1, -2));
    }
}
