// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class oba extends h9 {
    public final /* synthetic */ pba c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oba(pba pbaVar, Context context, g83 g83Var) {
        super(context, g83Var, false);
        this.c = pbaVar;
    }

    @Override // h9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(vo2.f(0.18f, -16777216, -1));
        pba pbaVar = this.c;
        xba xbaVar = pbaVar.y;
        wba wbaVar = xbaVar.F;
        final byte b2 = 0;
        boolean z = wbaVar != null && wbaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : xbaVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, kh6.M0(z ? 2131744953 : 2131744954, null), false, xbaVar.s);
        if (!xbaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: nba
            public final /* synthetic */ oba b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                oba obaVar = this.b;
                switch (b3) {
                    case 0:
                        xba xbaVar2 = obaVar.c.y;
                        lba lbaVar = xbaVar2.P;
                        if (!lbaVar.a) {
                            lba lbaVar2 = xbaVar2.N;
                            if (lbaVar2 != null) {
                                lbaVar.a = true;
                                lbaVar2.a = true;
                            } else {
                                lbaVar.a = true;
                            }
                            xbaVar2.g(true);
                            xbaVar2.e();
                            xbaVar2.O.a(xbaVar2);
                        }
                        oba obaVar2 = xbaVar2.f;
                        if (obaVar2 != null) {
                            obaVar2.a();
                            break;
                        }
                        break;
                    default:
                        xba xbaVar3 = obaVar.c.y;
                        lba lbaVar3 = xbaVar3.P;
                        if (lbaVar3.a) {
                            lba lbaVar4 = xbaVar3.N;
                            if (lbaVar4 != null) {
                                lbaVar3.a = false;
                                lbaVar4.a = false;
                            } else {
                                lbaVar3.a = false;
                            }
                            xbaVar3.g(true);
                            xbaVar3.e();
                            xbaVar3.O.a(xbaVar3);
                        }
                        oba obaVar3 = xbaVar3.f;
                        if (obaVar3 != null) {
                            obaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !xbaVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, kh6.M0(2131744952, null), false, xbaVar.s);
        if (xbaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: nba
            public final /* synthetic */ oba b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                oba obaVar = this.b;
                switch (b3) {
                    case 0:
                        xba xbaVar2 = obaVar.c.y;
                        lba lbaVar = xbaVar2.P;
                        if (!lbaVar.a) {
                            lba lbaVar2 = xbaVar2.N;
                            if (lbaVar2 != null) {
                                lbaVar.a = true;
                                lbaVar2.a = true;
                            } else {
                                lbaVar.a = true;
                            }
                            xbaVar2.g(true);
                            xbaVar2.e();
                            xbaVar2.O.a(xbaVar2);
                        }
                        oba obaVar2 = xbaVar2.f;
                        if (obaVar2 != null) {
                            obaVar2.a();
                            break;
                        }
                        break;
                    default:
                        xba xbaVar3 = obaVar.c.y;
                        lba lbaVar3 = xbaVar3.P;
                        if (lbaVar3.a) {
                            lba lbaVar4 = xbaVar3.N;
                            if (lbaVar4 != null) {
                                lbaVar3.a = false;
                                lbaVar4.a = false;
                            } else {
                                lbaVar3.a = false;
                            }
                            xbaVar3.g(true);
                            xbaVar3.e();
                            xbaVar3.O.a(xbaVar3);
                        }
                        oba obaVar3 = xbaVar3.f;
                        if (obaVar3 != null) {
                            obaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(nwb.H8, xbaVar.s, pbaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, k1f.o(-1, 8));
        String M0 = kh6.M0(z ? 2131744089 : 2131744032, null);
        g83 g83Var = xbaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        lxb.X(textView, nwb.j5, g83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, k1f.o(-1, -2));
    }
}
