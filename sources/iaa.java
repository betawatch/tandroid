// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class iaa extends g9 {
    public final /* synthetic */ jaa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iaa(jaa jaaVar, Context context, w73 w73Var) {
        super(context, w73Var, false);
        this.c = jaaVar;
    }

    @Override // g9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(mo2.f(0.18f, -16777216, -1));
        jaa jaaVar = this.c;
        raa raaVar = jaaVar.y;
        qaa qaaVar = raaVar.F;
        final byte b2 = 0;
        boolean z = qaaVar != null && qaaVar.f;
        b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : raaVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, ag6.M0(z ? 2131744961 : 2131744962, null), false, raaVar.s);
        if (!raaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: haa
            public final /* synthetic */ iaa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                iaa iaaVar = this.b;
                switch (b3) {
                    case 0:
                        raa raaVar2 = iaaVar.c.y;
                        faa faaVar = raaVar2.P;
                        if (!faaVar.a) {
                            faa faaVar2 = raaVar2.N;
                            if (faaVar2 != null) {
                                faaVar.a = true;
                                faaVar2.a = true;
                            } else {
                                faaVar.a = true;
                            }
                            raaVar2.g(true);
                            raaVar2.e();
                            raaVar2.O.a(raaVar2);
                        }
                        iaa iaaVar2 = raaVar2.f;
                        if (iaaVar2 != null) {
                            iaaVar2.a();
                            break;
                        }
                        break;
                    default:
                        raa raaVar3 = iaaVar.c.y;
                        faa faaVar3 = raaVar3.P;
                        if (faaVar3.a) {
                            faa faaVar4 = raaVar3.N;
                            if (faaVar4 != null) {
                                faaVar3.a = false;
                                faaVar4.a = false;
                            } else {
                                faaVar3.a = false;
                            }
                            raaVar3.g(true);
                            raaVar3.e();
                            raaVar3.O.a(raaVar3);
                        }
                        iaa iaaVar3 = raaVar3.f;
                        if (iaaVar3 != null) {
                            iaaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        b8 c2 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !raaVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, ag6.M0(2131744960, null), false, raaVar.s);
        if (raaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: haa
            public final /* synthetic */ iaa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                iaa iaaVar = this.b;
                switch (b3) {
                    case 0:
                        raa raaVar2 = iaaVar.c.y;
                        faa faaVar = raaVar2.P;
                        if (!faaVar.a) {
                            faa faaVar2 = raaVar2.N;
                            if (faaVar2 != null) {
                                faaVar.a = true;
                                faaVar2.a = true;
                            } else {
                                faaVar.a = true;
                            }
                            raaVar2.g(true);
                            raaVar2.e();
                            raaVar2.O.a(raaVar2);
                        }
                        iaa iaaVar2 = raaVar2.f;
                        if (iaaVar2 != null) {
                            iaaVar2.a();
                            break;
                        }
                        break;
                    default:
                        raa raaVar3 = iaaVar.c.y;
                        faa faaVar3 = raaVar3.P;
                        if (faaVar3.a) {
                            faa faaVar4 = raaVar3.N;
                            if (faaVar4 != null) {
                                faaVar3.a = false;
                                faaVar4.a = false;
                            } else {
                                faaVar3.a = false;
                            }
                            raaVar3.g(true);
                            raaVar3.e();
                            raaVar3.O.a(raaVar3);
                        }
                        iaa iaaVar3 = raaVar3.f;
                        if (iaaVar3 != null) {
                            iaaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View k8Var = new k8(lvb.H8, raaVar.s, jaaVar.getContext());
        k8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(k8Var, j0f.o(-1, 8));
        String M0 = ag6.M0(z ? 2131744097 : 2131744040, null);
        w73 w73Var = raaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        jwb.X(textView, lvb.j5, w73Var);
        textView.setPadding(pl.M(13.0f), pl.M(8.0f), pl.M(13.0f), pl.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(pl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, j0f.o(-1, -2));
    }
}
