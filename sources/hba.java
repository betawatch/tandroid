// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class hba extends h9 {
    public final /* synthetic */ iba c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hba(iba ibaVar, Context context, e83 e83Var) {
        super(context, e83Var, false);
        this.c = ibaVar;
    }

    @Override // h9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(vo2.f(0.18f, -16777216, -1));
        iba ibaVar = this.c;
        qba qbaVar = ibaVar.y;
        pba pbaVar = qbaVar.F;
        final byte b2 = 0;
        boolean z = pbaVar != null && pbaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : qbaVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, jh6.M0(z ? 2131744939 : 2131744940, null), false, qbaVar.s);
        if (!qbaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: gba
            public final /* synthetic */ hba b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                hba hbaVar = this.b;
                switch (b3) {
                    case 0:
                        qba qbaVar2 = hbaVar.c.y;
                        eba ebaVar = qbaVar2.P;
                        if (!ebaVar.a) {
                            eba ebaVar2 = qbaVar2.N;
                            if (ebaVar2 != null) {
                                ebaVar.a = true;
                                ebaVar2.a = true;
                            } else {
                                ebaVar.a = true;
                            }
                            qbaVar2.g(true);
                            qbaVar2.e();
                            qbaVar2.O.a(qbaVar2);
                        }
                        hba hbaVar2 = qbaVar2.f;
                        if (hbaVar2 != null) {
                            hbaVar2.a();
                            break;
                        }
                        break;
                    default:
                        qba qbaVar3 = hbaVar.c.y;
                        eba ebaVar3 = qbaVar3.P;
                        if (ebaVar3.a) {
                            eba ebaVar4 = qbaVar3.N;
                            if (ebaVar4 != null) {
                                ebaVar3.a = false;
                                ebaVar4.a = false;
                            } else {
                                ebaVar3.a = false;
                            }
                            qbaVar3.g(true);
                            qbaVar3.e();
                            qbaVar3.O.a(qbaVar3);
                        }
                        hba hbaVar3 = qbaVar3.f;
                        if (hbaVar3 != null) {
                            hbaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !qbaVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, jh6.M0(2131744938, null), false, qbaVar.s);
        if (qbaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: gba
            public final /* synthetic */ hba b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                hba hbaVar = this.b;
                switch (b3) {
                    case 0:
                        qba qbaVar2 = hbaVar.c.y;
                        eba ebaVar = qbaVar2.P;
                        if (!ebaVar.a) {
                            eba ebaVar2 = qbaVar2.N;
                            if (ebaVar2 != null) {
                                ebaVar.a = true;
                                ebaVar2.a = true;
                            } else {
                                ebaVar.a = true;
                            }
                            qbaVar2.g(true);
                            qbaVar2.e();
                            qbaVar2.O.a(qbaVar2);
                        }
                        hba hbaVar2 = qbaVar2.f;
                        if (hbaVar2 != null) {
                            hbaVar2.a();
                            break;
                        }
                        break;
                    default:
                        qba qbaVar3 = hbaVar.c.y;
                        eba ebaVar3 = qbaVar3.P;
                        if (ebaVar3.a) {
                            eba ebaVar4 = qbaVar3.N;
                            if (ebaVar4 != null) {
                                ebaVar3.a = false;
                                ebaVar4.a = false;
                            } else {
                                ebaVar3.a = false;
                            }
                            qbaVar3.g(true);
                            qbaVar3.e();
                            qbaVar3.O.a(qbaVar3);
                        }
                        hba hbaVar3 = qbaVar3.f;
                        if (hbaVar3 != null) {
                            hbaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(jwb.H8, qbaVar.s, ibaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, b1f.o(-1, 8));
        String M0 = jh6.M0(z ? 2131744075 : 2131744018, null);
        e83 e83Var = qbaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        hxb.X(textView, jwb.j5, e83Var);
        textView.setPadding(am.M(13.0f), am.M(8.0f), am.M(13.0f), am.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(am.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, b1f.o(-1, -2));
    }
}
