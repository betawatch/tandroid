// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class a9a extends f9 {
    public final /* synthetic */ b9a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9a(b9a b9aVar, Context context, w73 w73Var) {
        super(context, w73Var, false);
        this.c = b9aVar;
    }

    @Override // f9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(lo2.f(0.18f, -16777216, -1));
        b9a b9aVar = this.c;
        j9a j9aVar = b9aVar.y;
        i9a i9aVar = j9aVar.F;
        final byte b2 = 0;
        boolean z = i9aVar != null && i9aVar.f;
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : j9aVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, of6.M0(z ? 2131745004 : 2131745005, null), false, j9aVar.s);
        if (!j9aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: z8a
            public final /* synthetic */ a9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                a9a a9aVar = this.b;
                switch (b3) {
                    case 0:
                        j9a j9aVar2 = a9aVar.c.y;
                        x8a x8aVar = j9aVar2.P;
                        if (!x8aVar.a) {
                            x8a x8aVar2 = j9aVar2.N;
                            if (x8aVar2 != null) {
                                x8aVar.a = true;
                                x8aVar2.a = true;
                            } else {
                                x8aVar.a = true;
                            }
                            j9aVar2.g(true);
                            j9aVar2.e();
                            j9aVar2.O.a(j9aVar2);
                        }
                        a9a a9aVar2 = j9aVar2.f;
                        if (a9aVar2 != null) {
                            a9aVar2.a();
                            break;
                        }
                        break;
                    default:
                        j9a j9aVar3 = a9aVar.c.y;
                        x8a x8aVar3 = j9aVar3.P;
                        if (x8aVar3.a) {
                            x8a x8aVar4 = j9aVar3.N;
                            if (x8aVar4 != null) {
                                x8aVar3.a = false;
                                x8aVar4.a = false;
                            } else {
                                x8aVar3.a = false;
                            }
                            j9aVar3.g(true);
                            j9aVar3.e();
                            j9aVar3.O.a(j9aVar3);
                        }
                        a9a a9aVar3 = j9aVar3.f;
                        if (a9aVar3 != null) {
                            a9aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !j9aVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, of6.M0(2131745003, null), false, j9aVar.s);
        if (j9aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: z8a
            public final /* synthetic */ a9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                a9a a9aVar = this.b;
                switch (b3) {
                    case 0:
                        j9a j9aVar2 = a9aVar.c.y;
                        x8a x8aVar = j9aVar2.P;
                        if (!x8aVar.a) {
                            x8a x8aVar2 = j9aVar2.N;
                            if (x8aVar2 != null) {
                                x8aVar.a = true;
                                x8aVar2.a = true;
                            } else {
                                x8aVar.a = true;
                            }
                            j9aVar2.g(true);
                            j9aVar2.e();
                            j9aVar2.O.a(j9aVar2);
                        }
                        a9a a9aVar2 = j9aVar2.f;
                        if (a9aVar2 != null) {
                            a9aVar2.a();
                            break;
                        }
                        break;
                    default:
                        j9a j9aVar3 = a9aVar.c.y;
                        x8a x8aVar3 = j9aVar3.P;
                        if (x8aVar3.a) {
                            x8a x8aVar4 = j9aVar3.N;
                            if (x8aVar4 != null) {
                                x8aVar3.a = false;
                                x8aVar4.a = false;
                            } else {
                                x8aVar3.a = false;
                            }
                            j9aVar3.g(true);
                            j9aVar3.e();
                            j9aVar3.O.a(j9aVar3);
                        }
                        a9a a9aVar3 = j9aVar3.f;
                        if (a9aVar3 != null) {
                            a9aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View j8Var = new j8(wtb.H8, j9aVar.s, b9aVar.getContext());
        j8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, sye.o(-1, 8));
        String M0 = of6.M0(z ? 2131744142 : 2131744085, null);
        w73 w73Var = j9aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        uub.X(textView, wtb.j5, w73Var);
        textView.setPadding(ol.M(13.0f), ol.M(8.0f), ol.M(13.0f), ol.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(ol.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, sye.o(-1, -2));
    }
}
