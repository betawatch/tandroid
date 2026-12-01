// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class m8a extends f9 {
    public final /* synthetic */ n8a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8a(n8a n8aVar, Context context, d73 d73Var) {
        super(context, d73Var, false);
        this.c = n8aVar;
    }

    @Override // f9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(yn2.f(0.18f, -16777216, -1));
        n8a n8aVar = this.c;
        v8a v8aVar = n8aVar.y;
        u8a u8aVar = v8aVar.F;
        final byte b2 = 0;
        boolean z = u8aVar != null && u8aVar.f;
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : v8aVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, ue6.M0(z ? 2131745007 : 2131745008, null), false, v8aVar.s);
        if (!v8aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: l8a
            public final /* synthetic */ m8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                m8a m8aVar = this.b;
                switch (b3) {
                    case 0:
                        v8a v8aVar2 = m8aVar.c.y;
                        j8a j8aVar = v8aVar2.P;
                        if (!j8aVar.a) {
                            j8a j8aVar2 = v8aVar2.N;
                            if (j8aVar2 != null) {
                                j8aVar.a = true;
                                j8aVar2.a = true;
                            } else {
                                j8aVar.a = true;
                            }
                            v8aVar2.g(true);
                            v8aVar2.e();
                            v8aVar2.O.a(v8aVar2);
                        }
                        m8a m8aVar2 = v8aVar2.f;
                        if (m8aVar2 != null) {
                            m8aVar2.a();
                            break;
                        }
                        break;
                    default:
                        v8a v8aVar3 = m8aVar.c.y;
                        j8a j8aVar3 = v8aVar3.P;
                        if (j8aVar3.a) {
                            j8a j8aVar4 = v8aVar3.N;
                            if (j8aVar4 != null) {
                                j8aVar3.a = false;
                                j8aVar4.a = false;
                            } else {
                                j8aVar3.a = false;
                            }
                            v8aVar3.g(true);
                            v8aVar3.e();
                            v8aVar3.O.a(v8aVar3);
                        }
                        m8a m8aVar3 = v8aVar3.f;
                        if (m8aVar3 != null) {
                            m8aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !v8aVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, ue6.M0(2131745006, null), false, v8aVar.s);
        if (v8aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: l8a
            public final /* synthetic */ m8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                m8a m8aVar = this.b;
                switch (b3) {
                    case 0:
                        v8a v8aVar2 = m8aVar.c.y;
                        j8a j8aVar = v8aVar2.P;
                        if (!j8aVar.a) {
                            j8a j8aVar2 = v8aVar2.N;
                            if (j8aVar2 != null) {
                                j8aVar.a = true;
                                j8aVar2.a = true;
                            } else {
                                j8aVar.a = true;
                            }
                            v8aVar2.g(true);
                            v8aVar2.e();
                            v8aVar2.O.a(v8aVar2);
                        }
                        m8a m8aVar2 = v8aVar2.f;
                        if (m8aVar2 != null) {
                            m8aVar2.a();
                            break;
                        }
                        break;
                    default:
                        v8a v8aVar3 = m8aVar.c.y;
                        j8a j8aVar3 = v8aVar3.P;
                        if (j8aVar3.a) {
                            j8a j8aVar4 = v8aVar3.N;
                            if (j8aVar4 != null) {
                                j8aVar3.a = false;
                                j8aVar4.a = false;
                            } else {
                                j8aVar3.a = false;
                            }
                            v8aVar3.g(true);
                            v8aVar3.e();
                            v8aVar3.O.a(v8aVar3);
                        }
                        m8a m8aVar3 = v8aVar3.f;
                        if (m8aVar3 != null) {
                            m8aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View j8Var = new j8(etb.H8, v8aVar.s, n8aVar.getContext());
        j8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, vxe.o(-1, 8));
        String M0 = ue6.M0(z ? 2131744146 : 2131744089, null);
        d73 d73Var = v8aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        cub.X(textView, etb.j5, d73Var);
        textView.setPadding(gl.M(13.0f), gl.M(8.0f), gl.M(13.0f), gl.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(gl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, vxe.o(-1, -2));
    }
}
