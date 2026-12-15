// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class rca extends i9 {
    public final /* synthetic */ sca c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rca(sca scaVar, Context context, s83 s83Var) {
        super(context, s83Var, false);
        this.c = scaVar;
    }

    @Override // i9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(hp2.f(0.18f, -16777216, -1));
        sca scaVar = this.c;
        ada adaVar = scaVar.y;
        zca zcaVar = adaVar.F;
        final byte b2 = 0;
        boolean z = zcaVar != null && zcaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : adaVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, ki6.M0(z ? 2131744923 : 2131744924, null), false, adaVar.s);
        if (!adaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: qca
            public final /* synthetic */ rca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                rca rcaVar = this.b;
                switch (b3) {
                    case 0:
                        ada adaVar2 = rcaVar.c.y;
                        oca ocaVar = adaVar2.P;
                        if (!ocaVar.a) {
                            oca ocaVar2 = adaVar2.N;
                            if (ocaVar2 != null) {
                                ocaVar.a = true;
                                ocaVar2.a = true;
                            } else {
                                ocaVar.a = true;
                            }
                            adaVar2.g(true);
                            adaVar2.e();
                            adaVar2.O.a(adaVar2);
                        }
                        rca rcaVar2 = adaVar2.f;
                        if (rcaVar2 != null) {
                            rcaVar2.a();
                            break;
                        }
                        break;
                    default:
                        ada adaVar3 = rcaVar.c.y;
                        oca ocaVar3 = adaVar3.P;
                        if (ocaVar3.a) {
                            oca ocaVar4 = adaVar3.N;
                            if (ocaVar4 != null) {
                                ocaVar3.a = false;
                                ocaVar4.a = false;
                            } else {
                                ocaVar3.a = false;
                            }
                            adaVar3.g(true);
                            adaVar3.e();
                            adaVar3.O.a(adaVar3);
                        }
                        rca rcaVar3 = adaVar3.f;
                        if (rcaVar3 != null) {
                            rcaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !adaVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, ki6.M0(2131744922, null), false, adaVar.s);
        if (adaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: qca
            public final /* synthetic */ rca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                rca rcaVar = this.b;
                switch (b3) {
                    case 0:
                        ada adaVar2 = rcaVar.c.y;
                        oca ocaVar = adaVar2.P;
                        if (!ocaVar.a) {
                            oca ocaVar2 = adaVar2.N;
                            if (ocaVar2 != null) {
                                ocaVar.a = true;
                                ocaVar2.a = true;
                            } else {
                                ocaVar.a = true;
                            }
                            adaVar2.g(true);
                            adaVar2.e();
                            adaVar2.O.a(adaVar2);
                        }
                        rca rcaVar2 = adaVar2.f;
                        if (rcaVar2 != null) {
                            rcaVar2.a();
                            break;
                        }
                        break;
                    default:
                        ada adaVar3 = rcaVar.c.y;
                        oca ocaVar3 = adaVar3.P;
                        if (ocaVar3.a) {
                            oca ocaVar4 = adaVar3.N;
                            if (ocaVar4 != null) {
                                ocaVar3.a = false;
                                ocaVar4.a = false;
                            } else {
                                ocaVar3.a = false;
                            }
                            adaVar3.g(true);
                            adaVar3.e();
                            adaVar3.O.a(adaVar3);
                        }
                        rca rcaVar3 = adaVar3.f;
                        if (rcaVar3 != null) {
                            rcaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(gyb.B8, adaVar.s, scaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, l3f.o(-1, 8));
        String M0 = ki6.M0(z ? 2131744059 : 2131744002, null);
        s83 s83Var = adaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        izb.X(textView, gyb.d5, s83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, l3f.o(-1, -2));
    }
}
