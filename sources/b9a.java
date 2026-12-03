// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class b9a extends f9 {
    public final /* synthetic */ c9a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9a(c9a c9aVar, Context context, x73 x73Var) {
        super(context, x73Var, false);
        this.c = c9aVar;
    }

    @Override // f9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(mo2.f(0.18f, -16777216, -1));
        c9a c9aVar = this.c;
        k9a k9aVar = c9aVar.y;
        j9a j9aVar = k9aVar.F;
        final byte b2 = 0;
        boolean z = j9aVar != null && j9aVar.f;
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : k9aVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, qf6.M0(z ? 2131745001 : 2131745002, null), false, k9aVar.s);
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
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !k9aVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, qf6.M0(2131745000, null), false, k9aVar.s);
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
        View j8Var = new j8(wtb.H8, k9aVar.s, c9aVar.getContext());
        j8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, sye.o(-1, 8));
        String M0 = qf6.M0(z ? 2131744139 : 2131744082, null);
        x73 x73Var = k9aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        uub.X(textView, wtb.j5, x73Var);
        textView.setPadding(pl.M(13.0f), pl.M(8.0f), pl.M(13.0f), pl.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(pl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, sye.o(-1, -2));
    }
}
