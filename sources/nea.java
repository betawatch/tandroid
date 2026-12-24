// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class nea extends i9 {
    public final /* synthetic */ oea c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nea(oea oeaVar, Context context, n83 n83Var) {
        super(context, n83Var, false);
        this.c = oeaVar;
    }

    @Override // i9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(fp2.f(0.18f, -16777216, -1));
        oea oeaVar = this.c;
        wea weaVar = oeaVar.y;
        vea veaVar = weaVar.F;
        final byte b2 = 0;
        boolean z = veaVar != null && veaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : weaVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, wi6.M0(z ? 2131744844 : 2131744845, null), false, weaVar.s);
        if (!weaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: mea
            public final /* synthetic */ nea b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                nea neaVar = this.b;
                switch (b3) {
                    case 0:
                        wea weaVar2 = neaVar.c.y;
                        kea keaVar = weaVar2.P;
                        if (!keaVar.a) {
                            kea keaVar2 = weaVar2.N;
                            if (keaVar2 != null) {
                                keaVar.a = true;
                                keaVar2.a = true;
                            } else {
                                keaVar.a = true;
                            }
                            weaVar2.g(true);
                            weaVar2.e();
                            weaVar2.O.a(weaVar2);
                        }
                        nea neaVar2 = weaVar2.f;
                        if (neaVar2 != null) {
                            neaVar2.a();
                            break;
                        }
                        break;
                    default:
                        wea weaVar3 = neaVar.c.y;
                        kea keaVar3 = weaVar3.P;
                        if (keaVar3.a) {
                            kea keaVar4 = weaVar3.N;
                            if (keaVar4 != null) {
                                keaVar3.a = false;
                                keaVar4.a = false;
                            } else {
                                keaVar3.a = false;
                            }
                            weaVar3.g(true);
                            weaVar3.e();
                            weaVar3.O.a(weaVar3);
                        }
                        nea neaVar3 = weaVar3.f;
                        if (neaVar3 != null) {
                            neaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !weaVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, wi6.M0(2131744843, null), false, weaVar.s);
        if (weaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: mea
            public final /* synthetic */ nea b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                nea neaVar = this.b;
                switch (b3) {
                    case 0:
                        wea weaVar2 = neaVar.c.y;
                        kea keaVar = weaVar2.P;
                        if (!keaVar.a) {
                            kea keaVar2 = weaVar2.N;
                            if (keaVar2 != null) {
                                keaVar.a = true;
                                keaVar2.a = true;
                            } else {
                                keaVar.a = true;
                            }
                            weaVar2.g(true);
                            weaVar2.e();
                            weaVar2.O.a(weaVar2);
                        }
                        nea neaVar2 = weaVar2.f;
                        if (neaVar2 != null) {
                            neaVar2.a();
                            break;
                        }
                        break;
                    default:
                        wea weaVar3 = neaVar.c.y;
                        kea keaVar3 = weaVar3.P;
                        if (keaVar3.a) {
                            kea keaVar4 = weaVar3.N;
                            if (keaVar4 != null) {
                                keaVar3.a = false;
                                keaVar4.a = false;
                            } else {
                                keaVar3.a = false;
                            }
                            weaVar3.g(true);
                            weaVar3.e();
                            weaVar3.O.a(weaVar3);
                        }
                        nea neaVar3 = weaVar3.f;
                        if (neaVar3 != null) {
                            neaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(p0c.B8, weaVar.s, oeaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, n6f.o(-1, 8));
        String M0 = wi6.M0(z ? 2131743980 : 2131743923, null);
        n83 n83Var = weaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        r1c.X(textView, p0c.d5, n83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, n6f.o(-1, -2));
    }
}
