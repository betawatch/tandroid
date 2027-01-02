// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class a3a extends i9 {
    public final /* synthetic */ b3a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3a(b3a b3aVar, Context context, e53 e53Var) {
        super(context, e53Var, false);
        this.c = b3aVar;
    }

    @Override // i9
    public final void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(im2.f(0.18f, -16777216, -1));
        b3a b3aVar = this.c;
        i3a i3aVar = b3aVar.y;
        h3a h3aVar = i3aVar.I;
        final byte b2 = 0;
        boolean z = h3aVar != null && h3aVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : i3aVar.S.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, md6.M0(z ? 2131744781 : 2131744782, null), false, i3aVar.s);
        if (!i3aVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: z2a
            public final /* synthetic */ a3a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                a3a a3aVar = this.b;
                switch (b3) {
                    case 0:
                        i3a i3aVar2 = a3aVar.c.y;
                        x2a x2aVar = i3aVar2.S;
                        if (!x2aVar.a) {
                            x2a x2aVar2 = i3aVar2.Q;
                            if (x2aVar2 != null) {
                                x2aVar.a = true;
                                x2aVar2.a = true;
                            } else {
                                x2aVar.a = true;
                            }
                            i3aVar2.g(true);
                            i3aVar2.e();
                            i3aVar2.R.a(i3aVar2);
                        }
                        a3a a3aVar2 = i3aVar2.f;
                        if (a3aVar2 != null) {
                            a3aVar2.a();
                            break;
                        }
                        break;
                    default:
                        i3a i3aVar3 = a3aVar.c.y;
                        x2a x2aVar3 = i3aVar3.S;
                        if (x2aVar3.a) {
                            x2a x2aVar4 = i3aVar3.Q;
                            if (x2aVar4 != null) {
                                x2aVar3.a = false;
                                x2aVar4.a = false;
                            } else {
                                x2aVar3.a = false;
                            }
                            i3aVar3.g(true);
                            i3aVar3.e();
                            i3aVar3.R.a(i3aVar3);
                        }
                        a3a a3aVar3 = i3aVar3.f;
                        if (a3aVar3 != null) {
                            a3aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !i3aVar.S.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, md6.M0(2131744780, null), false, i3aVar.s);
        if (i3aVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: z2a
            public final /* synthetic */ a3a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                a3a a3aVar = this.b;
                switch (b3) {
                    case 0:
                        i3a i3aVar2 = a3aVar.c.y;
                        x2a x2aVar = i3aVar2.S;
                        if (!x2aVar.a) {
                            x2a x2aVar2 = i3aVar2.Q;
                            if (x2aVar2 != null) {
                                x2aVar.a = true;
                                x2aVar2.a = true;
                            } else {
                                x2aVar.a = true;
                            }
                            i3aVar2.g(true);
                            i3aVar2.e();
                            i3aVar2.R.a(i3aVar2);
                        }
                        a3a a3aVar2 = i3aVar2.f;
                        if (a3aVar2 != null) {
                            a3aVar2.a();
                            break;
                        }
                        break;
                    default:
                        i3a i3aVar3 = a3aVar.c.y;
                        x2a x2aVar3 = i3aVar3.S;
                        if (x2aVar3.a) {
                            x2a x2aVar4 = i3aVar3.Q;
                            if (x2aVar4 != null) {
                                x2aVar3.a = false;
                                x2aVar4.a = false;
                            } else {
                                x2aVar3.a = false;
                            }
                            i3aVar3.g(true);
                            i3aVar3.e();
                            i3aVar3.R.a(i3aVar3);
                        }
                        a3a a3aVar3 = i3aVar3.f;
                        if (a3aVar3 != null) {
                            a3aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(eve.B8, i3aVar.s, b3aVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, f2i.o(-1, 8));
        String M0 = md6.M0(z ? 2131743863 : 2131743797, null);
        e53 e53Var = i3aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        fwe.X(textView, eve.d5, e53Var);
        textView.setPadding(pm.M(13.0f), pm.M(8.0f), pm.M(13.0f), pm.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(pm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, f2i.o(-1, -2));
    }
}
