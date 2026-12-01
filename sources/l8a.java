// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class l8a extends f9 {
    public final /* synthetic */ m8a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8a(m8a m8aVar, Context context, d73 d73Var) {
        super(context, d73Var, false);
        this.c = m8aVar;
    }

    @Override // f9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(yn2.f(0.18f, -16777216, -1));
        m8a m8aVar = this.c;
        u8a u8aVar = m8aVar.y;
        t8a t8aVar = u8aVar.F;
        final byte b2 = 0;
        boolean z = t8aVar != null && t8aVar.f;
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : u8aVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, ve6.M0(z ? 2131745009 : 2131745010, null), false, u8aVar.s);
        if (!u8aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: k8a
            public final /* synthetic */ l8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                l8a l8aVar = this.b;
                switch (b3) {
                    case 0:
                        u8a u8aVar2 = l8aVar.c.y;
                        i8a i8aVar = u8aVar2.P;
                        if (!i8aVar.a) {
                            i8a i8aVar2 = u8aVar2.N;
                            if (i8aVar2 != null) {
                                i8aVar.a = true;
                                i8aVar2.a = true;
                            } else {
                                i8aVar.a = true;
                            }
                            u8aVar2.g(true);
                            u8aVar2.e();
                            u8aVar2.O.a(u8aVar2);
                        }
                        l8a l8aVar2 = u8aVar2.f;
                        if (l8aVar2 != null) {
                            l8aVar2.a();
                            break;
                        }
                        break;
                    default:
                        u8a u8aVar3 = l8aVar.c.y;
                        i8a i8aVar3 = u8aVar3.P;
                        if (i8aVar3.a) {
                            i8a i8aVar4 = u8aVar3.N;
                            if (i8aVar4 != null) {
                                i8aVar3.a = false;
                                i8aVar4.a = false;
                            } else {
                                i8aVar3.a = false;
                            }
                            u8aVar3.g(true);
                            u8aVar3.e();
                            u8aVar3.O.a(u8aVar3);
                        }
                        l8a l8aVar3 = u8aVar3.f;
                        if (l8aVar3 != null) {
                            l8aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !u8aVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, ve6.M0(2131745008, null), false, u8aVar.s);
        if (u8aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: k8a
            public final /* synthetic */ l8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                l8a l8aVar = this.b;
                switch (b3) {
                    case 0:
                        u8a u8aVar2 = l8aVar.c.y;
                        i8a i8aVar = u8aVar2.P;
                        if (!i8aVar.a) {
                            i8a i8aVar2 = u8aVar2.N;
                            if (i8aVar2 != null) {
                                i8aVar.a = true;
                                i8aVar2.a = true;
                            } else {
                                i8aVar.a = true;
                            }
                            u8aVar2.g(true);
                            u8aVar2.e();
                            u8aVar2.O.a(u8aVar2);
                        }
                        l8a l8aVar2 = u8aVar2.f;
                        if (l8aVar2 != null) {
                            l8aVar2.a();
                            break;
                        }
                        break;
                    default:
                        u8a u8aVar3 = l8aVar.c.y;
                        i8a i8aVar3 = u8aVar3.P;
                        if (i8aVar3.a) {
                            i8a i8aVar4 = u8aVar3.N;
                            if (i8aVar4 != null) {
                                i8aVar3.a = false;
                                i8aVar4.a = false;
                            } else {
                                i8aVar3.a = false;
                            }
                            u8aVar3.g(true);
                            u8aVar3.e();
                            u8aVar3.O.a(u8aVar3);
                        }
                        l8a l8aVar3 = u8aVar3.f;
                        if (l8aVar3 != null) {
                            l8aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View j8Var = new j8(ctb.H8, u8aVar.s, m8aVar.getContext());
        j8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, uxe.o(-1, 8));
        String M0 = ve6.M0(z ? 2131744148 : 2131744091, null);
        d73 d73Var = u8aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        aub.X(textView, ctb.j5, d73Var);
        textView.setPadding(gl.M(13.0f), gl.M(8.0f), gl.M(13.0f), gl.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(gl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, uxe.o(-1, -2));
    }
}
