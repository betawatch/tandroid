// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class oca extends i9 {
    public final /* synthetic */ pca c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oca(pca pcaVar, Context context, s83 s83Var) {
        super(context, s83Var, false);
        this.c = pcaVar;
    }

    @Override // i9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(hp2.f(0.18f, -16777216, -1));
        pca pcaVar = this.c;
        xca xcaVar = pcaVar.y;
        wca wcaVar = xcaVar.F;
        final byte b2 = 0;
        boolean z = wcaVar != null && wcaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : xcaVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, hi6.M0(z ? 2131744923 : 2131744924, null), false, xcaVar.s);
        if (!xcaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: nca
            public final /* synthetic */ oca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                oca ocaVar = this.b;
                switch (b3) {
                    case 0:
                        xca xcaVar2 = ocaVar.c.y;
                        lca lcaVar = xcaVar2.P;
                        if (!lcaVar.a) {
                            lca lcaVar2 = xcaVar2.N;
                            if (lcaVar2 != null) {
                                lcaVar.a = true;
                                lcaVar2.a = true;
                            } else {
                                lcaVar.a = true;
                            }
                            xcaVar2.g(true);
                            xcaVar2.e();
                            xcaVar2.O.a(xcaVar2);
                        }
                        oca ocaVar2 = xcaVar2.f;
                        if (ocaVar2 != null) {
                            ocaVar2.a();
                            break;
                        }
                        break;
                    default:
                        xca xcaVar3 = ocaVar.c.y;
                        lca lcaVar3 = xcaVar3.P;
                        if (lcaVar3.a) {
                            lca lcaVar4 = xcaVar3.N;
                            if (lcaVar4 != null) {
                                lcaVar3.a = false;
                                lcaVar4.a = false;
                            } else {
                                lcaVar3.a = false;
                            }
                            xcaVar3.g(true);
                            xcaVar3.e();
                            xcaVar3.O.a(xcaVar3);
                        }
                        oca ocaVar3 = xcaVar3.f;
                        if (ocaVar3 != null) {
                            ocaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !xcaVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, hi6.M0(2131744922, null), false, xcaVar.s);
        if (xcaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: nca
            public final /* synthetic */ oca b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                oca ocaVar = this.b;
                switch (b3) {
                    case 0:
                        xca xcaVar2 = ocaVar.c.y;
                        lca lcaVar = xcaVar2.P;
                        if (!lcaVar.a) {
                            lca lcaVar2 = xcaVar2.N;
                            if (lcaVar2 != null) {
                                lcaVar.a = true;
                                lcaVar2.a = true;
                            } else {
                                lcaVar.a = true;
                            }
                            xcaVar2.g(true);
                            xcaVar2.e();
                            xcaVar2.O.a(xcaVar2);
                        }
                        oca ocaVar2 = xcaVar2.f;
                        if (ocaVar2 != null) {
                            ocaVar2.a();
                            break;
                        }
                        break;
                    default:
                        xca xcaVar3 = ocaVar.c.y;
                        lca lcaVar3 = xcaVar3.P;
                        if (lcaVar3.a) {
                            lca lcaVar4 = xcaVar3.N;
                            if (lcaVar4 != null) {
                                lcaVar3.a = false;
                                lcaVar4.a = false;
                            } else {
                                lcaVar3.a = false;
                            }
                            xcaVar3.g(true);
                            xcaVar3.e();
                            xcaVar3.O.a(xcaVar3);
                        }
                        oca ocaVar3 = xcaVar3.f;
                        if (ocaVar3 != null) {
                            ocaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(cyb.B8, xcaVar.s, pcaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, h3f.o(-1, 8));
        String M0 = hi6.M0(z ? 2131744059 : 2131744002, null);
        s83 s83Var = xcaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        ezb.X(textView, cyb.d5, s83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, h3f.o(-1, -2));
    }
}
