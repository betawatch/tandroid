// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class i6a extends f9 {
    public final /* synthetic */ j6a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6a(j6a j6aVar, Context context, f73 f73Var) {
        super(context, f73Var, false);
        this.c = j6aVar;
    }

    @Override // f9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(co2.f(0.18f, -16777216, -1));
        j6a j6aVar = this.c;
        r6a r6aVar = j6aVar.y;
        q6a q6aVar = r6aVar.F;
        final byte b2 = 0;
        boolean z = q6aVar != null && q6aVar.f;
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : r6aVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, nd6.M0(z ? 2131744985 : 2131744986, null), false, r6aVar.s);
        if (!r6aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: h6a
            public final /* synthetic */ i6a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                i6a i6aVar = this.b;
                switch (b3) {
                    case 0:
                        r6a r6aVar2 = i6aVar.c.y;
                        f6a f6aVar = r6aVar2.P;
                        if (!f6aVar.a) {
                            f6a f6aVar2 = r6aVar2.N;
                            if (f6aVar2 != null) {
                                f6aVar.a = true;
                                f6aVar2.a = true;
                            } else {
                                f6aVar.a = true;
                            }
                            r6aVar2.g(true);
                            r6aVar2.e();
                            r6aVar2.O.a(r6aVar2);
                        }
                        i6a i6aVar2 = r6aVar2.f;
                        if (i6aVar2 != null) {
                            i6aVar2.a();
                            break;
                        }
                        break;
                    default:
                        r6a r6aVar3 = i6aVar.c.y;
                        f6a f6aVar3 = r6aVar3.P;
                        if (f6aVar3.a) {
                            f6a f6aVar4 = r6aVar3.N;
                            if (f6aVar4 != null) {
                                f6aVar3.a = false;
                                f6aVar4.a = false;
                            } else {
                                f6aVar3.a = false;
                            }
                            r6aVar3.g(true);
                            r6aVar3.e();
                            r6aVar3.O.a(r6aVar3);
                        }
                        i6a i6aVar3 = r6aVar3.f;
                        if (i6aVar3 != null) {
                            i6aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !r6aVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, nd6.M0(2131744984, null), false, r6aVar.s);
        if (r6aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: h6a
            public final /* synthetic */ i6a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                i6a i6aVar = this.b;
                switch (b3) {
                    case 0:
                        r6a r6aVar2 = i6aVar.c.y;
                        f6a f6aVar = r6aVar2.P;
                        if (!f6aVar.a) {
                            f6a f6aVar2 = r6aVar2.N;
                            if (f6aVar2 != null) {
                                f6aVar.a = true;
                                f6aVar2.a = true;
                            } else {
                                f6aVar.a = true;
                            }
                            r6aVar2.g(true);
                            r6aVar2.e();
                            r6aVar2.O.a(r6aVar2);
                        }
                        i6a i6aVar2 = r6aVar2.f;
                        if (i6aVar2 != null) {
                            i6aVar2.a();
                            break;
                        }
                        break;
                    default:
                        r6a r6aVar3 = i6aVar.c.y;
                        f6a f6aVar3 = r6aVar3.P;
                        if (f6aVar3.a) {
                            f6a f6aVar4 = r6aVar3.N;
                            if (f6aVar4 != null) {
                                f6aVar3.a = false;
                                f6aVar4.a = false;
                            } else {
                                f6aVar3.a = false;
                            }
                            r6aVar3.g(true);
                            r6aVar3.e();
                            r6aVar3.O.a(r6aVar3);
                        }
                        i6a i6aVar3 = r6aVar3.f;
                        if (i6aVar3 != null) {
                            i6aVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View j8Var = new j8(brb.H8, r6aVar.s, j6aVar.getContext());
        j8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, dve.o(-1, 8));
        String M0 = nd6.M0(z ? 2131744124 : 2131744067, null);
        f73 f73Var = r6aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        asb.X(textView, brb.j5, f73Var);
        textView.setPadding(hm.L(13.0f), hm.L(8.0f), hm.L(13.0f), hm.L(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(hm.L(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, dve.o(-1, -2));
    }
}
