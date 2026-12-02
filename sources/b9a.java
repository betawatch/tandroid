// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class b9a extends f9 {
    public final /* synthetic */ c9a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9a(c9a c9aVar, Context context, w73 w73Var) {
        super(context, w73Var, false);
        this.c = c9aVar;
    }

    @Override // f9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(lo2.f(0.18f, -16777216, -1));
        c9a c9aVar = this.c;
        k9a k9aVar = c9aVar.y;
        j9a j9aVar = k9aVar.F;
        final byte b2 = 0;
        boolean z = j9aVar != null && j9aVar.f;
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : k9aVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, pf6.M0(z ? 2131745004 : 2131745005, null), false, k9aVar.s);
        if (!k9aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: a9a
            public final /* synthetic */ b9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                b9a b9aVar = this.b;
                switch (b3) {
                    case 0:
                        k9a k9aVar2 = b9aVar.c.y;
                        y8a y8aVar = k9aVar2.P;
                        if (!y8aVar.a) {
                            y8a y8aVar2 = k9aVar2.N;
                            if (y8aVar2 != null) {
                                y8aVar.a = true;
                                y8aVar2.a = true;
                            } else {
                                y8aVar.a = true;
                            }
                            k9aVar2.g(true);
                            k9aVar2.e();
                            k9aVar2.O.a(k9aVar2);
                        }
                        b9a b9aVar2 = k9aVar2.f;
                        if (b9aVar2 != null) {
                            b9aVar2.a();
                            break;
                        }
                        break;
                    default:
                        k9a k9aVar3 = b9aVar.c.y;
                        y8a y8aVar3 = k9aVar3.P;
                        if (y8aVar3.a) {
                            y8a y8aVar4 = k9aVar3.N;
                            if (y8aVar4 != null) {
                                y8aVar3.a = false;
                                y8aVar4.a = false;
                            } else {
                                y8aVar3.a = false;
                            }
                            k9aVar3.g(true);
                            k9aVar3.e();
                            k9aVar3.O.a(k9aVar3);
                        }
                        b9a b9aVar3 = k9aVar3.f;
                        if (b9aVar3 != null) {
                            b9aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !k9aVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, pf6.M0(2131745003, null), false, k9aVar.s);
        if (k9aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: a9a
            public final /* synthetic */ b9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                b9a b9aVar = this.b;
                switch (b3) {
                    case 0:
                        k9a k9aVar2 = b9aVar.c.y;
                        y8a y8aVar = k9aVar2.P;
                        if (!y8aVar.a) {
                            y8a y8aVar2 = k9aVar2.N;
                            if (y8aVar2 != null) {
                                y8aVar.a = true;
                                y8aVar2.a = true;
                            } else {
                                y8aVar.a = true;
                            }
                            k9aVar2.g(true);
                            k9aVar2.e();
                            k9aVar2.O.a(k9aVar2);
                        }
                        b9a b9aVar2 = k9aVar2.f;
                        if (b9aVar2 != null) {
                            b9aVar2.a();
                            break;
                        }
                        break;
                    default:
                        k9a k9aVar3 = b9aVar.c.y;
                        y8a y8aVar3 = k9aVar3.P;
                        if (y8aVar3.a) {
                            y8a y8aVar4 = k9aVar3.N;
                            if (y8aVar4 != null) {
                                y8aVar3.a = false;
                                y8aVar4.a = false;
                            } else {
                                y8aVar3.a = false;
                            }
                            k9aVar3.g(true);
                            k9aVar3.e();
                            k9aVar3.O.a(k9aVar3);
                        }
                        b9a b9aVar3 = k9aVar3.f;
                        if (b9aVar3 != null) {
                            b9aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View j8Var = new j8(xtb.H8, k9aVar.s, c9aVar.getContext());
        j8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, tye.o(-1, 8));
        String M0 = pf6.M0(z ? 2131744142 : 2131744085, null);
        w73 w73Var = k9aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        vub.X(textView, xtb.j5, w73Var);
        textView.setPadding(ol.M(13.0f), ol.M(8.0f), ol.M(13.0f), ol.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(ol.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, tye.o(-1, -2));
    }
}
