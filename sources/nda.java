// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class nda extends g9 {
    public final /* synthetic */ oda c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nda(oda odaVar, Context context, y73 y73Var) {
        super(context, y73Var, false);
        this.c = odaVar;
    }

    @Override // g9
    public final void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(so2.f(0.18f, -16777216, -1));
        oda odaVar = this.c;
        wda wdaVar = odaVar.y;
        vda vdaVar = wdaVar.I;
        final byte b2 = 0;
        boolean z = vdaVar != null && vdaVar.f;
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : wdaVar.S.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, fj6.M0(z ? 2131744783 : 2131744784, null), false, wdaVar.s);
        if (!wdaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: mda
            public final /* synthetic */ nda b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                nda ndaVar = this.b;
                switch (b3) {
                    case 0:
                        wda wdaVar2 = ndaVar.c.y;
                        kda kdaVar = wdaVar2.S;
                        if (!kdaVar.a) {
                            kda kdaVar2 = wdaVar2.Q;
                            if (kdaVar2 != null) {
                                kdaVar.a = true;
                                kdaVar2.a = true;
                            } else {
                                kdaVar.a = true;
                            }
                            wdaVar2.g(true);
                            wdaVar2.e();
                            wdaVar2.R.a(wdaVar2);
                        }
                        nda ndaVar2 = wdaVar2.f;
                        if (ndaVar2 != null) {
                            ndaVar2.a();
                            break;
                        }
                        break;
                    default:
                        wda wdaVar3 = ndaVar.c.y;
                        kda kdaVar3 = wdaVar3.S;
                        if (kdaVar3.a) {
                            kda kdaVar4 = wdaVar3.Q;
                            if (kdaVar4 != null) {
                                kdaVar3.a = false;
                                kdaVar4.a = false;
                            } else {
                                kdaVar3.a = false;
                            }
                            wdaVar3.g(true);
                            wdaVar3.e();
                            wdaVar3.R.a(wdaVar3);
                        }
                        nda ndaVar3 = wdaVar3.f;
                        if (ndaVar3 != null) {
                            ndaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !wdaVar.S.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, fj6.M0(2131744782, null), false, wdaVar.s);
        if (wdaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: mda
            public final /* synthetic */ nda b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                nda ndaVar = this.b;
                switch (b3) {
                    case 0:
                        wda wdaVar2 = ndaVar.c.y;
                        kda kdaVar = wdaVar2.S;
                        if (!kdaVar.a) {
                            kda kdaVar2 = wdaVar2.Q;
                            if (kdaVar2 != null) {
                                kdaVar.a = true;
                                kdaVar2.a = true;
                            } else {
                                kdaVar.a = true;
                            }
                            wdaVar2.g(true);
                            wdaVar2.e();
                            wdaVar2.R.a(wdaVar2);
                        }
                        nda ndaVar2 = wdaVar2.f;
                        if (ndaVar2 != null) {
                            ndaVar2.a();
                            break;
                        }
                        break;
                    default:
                        wda wdaVar3 = ndaVar.c.y;
                        kda kdaVar3 = wdaVar3.S;
                        if (kdaVar3.a) {
                            kda kdaVar4 = wdaVar3.Q;
                            if (kdaVar4 != null) {
                                kdaVar3.a = false;
                                kdaVar4.a = false;
                            } else {
                                kdaVar3.a = false;
                            }
                            wdaVar3.g(true);
                            wdaVar3.e();
                            wdaVar3.R.a(wdaVar3);
                        }
                        nda ndaVar3 = wdaVar3.f;
                        if (ndaVar3 != null) {
                            ndaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View j8Var = new j8(yle.B8, wdaVar.s, odaVar.getContext());
        j8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, euh.o(-1, 8));
        String M0 = fj6.M0(z ? 2131743918 : 2131743861, null);
        y73 y73Var = wdaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        ane.X(textView, yle.d5, y73Var);
        textView.setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(nm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, euh.o(-1, -2));
    }
}
