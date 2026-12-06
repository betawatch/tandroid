// default package

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class taa extends h9 {
    public final /* synthetic */ uaa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public taa(uaa uaaVar, Context context, b83 b83Var) {
        super(context, b83Var, false);
        this.c = uaaVar;
    }

    @Override // h9
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        final byte b = 1;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(qo2.f(0.18f, -16777216, -1));
        uaa uaaVar = this.c;
        cba cbaVar = uaaVar.y;
        bba bbaVar = cbaVar.F;
        final byte b2 = 0;
        boolean z = bbaVar != null && bbaVar.f;
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, z ? R.drawable.menu_views_reposts : cbaVar.P.a ? R.drawable.menu_views_reactions2 : R.drawable.menu_views_reactions, fg6.M0(z ? 2131744962 : 2131744963, null), false, cbaVar.s);
        if (!cbaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) { // from class: saa
            public final /* synthetic */ taa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                taa taaVar = this.b;
                switch (b3) {
                    case 0:
                        cba cbaVar2 = taaVar.c.y;
                        qaa qaaVar = cbaVar2.P;
                        if (!qaaVar.a) {
                            qaa qaaVar2 = cbaVar2.N;
                            if (qaaVar2 != null) {
                                qaaVar.a = true;
                                qaaVar2.a = true;
                            } else {
                                qaaVar.a = true;
                            }
                            cbaVar2.g(true);
                            cbaVar2.e();
                            cbaVar2.O.a(cbaVar2);
                        }
                        taa taaVar2 = cbaVar2.f;
                        if (taaVar2 != null) {
                            taaVar2.a();
                            break;
                        }
                        break;
                    default:
                        cba cbaVar3 = taaVar.c.y;
                        qaa qaaVar3 = cbaVar3.P;
                        if (qaaVar3.a) {
                            qaa qaaVar4 = cbaVar3.N;
                            if (qaaVar4 != null) {
                                qaaVar3.a = false;
                                qaaVar4.a = false;
                            } else {
                                qaaVar3.a = false;
                            }
                            cbaVar3.g(true);
                            cbaVar3.e();
                            cbaVar3.O.a(cbaVar3);
                        }
                        taa taaVar3 = cbaVar3.f;
                        if (taaVar3 != null) {
                            taaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !cbaVar.P.a ? R.drawable.menu_views_recent2 : R.drawable.menu_views_recent, fg6.M0(2131744961, null), false, cbaVar.s);
        if (cbaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: saa
            public final /* synthetic */ taa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                taa taaVar = this.b;
                switch (b3) {
                    case 0:
                        cba cbaVar2 = taaVar.c.y;
                        qaa qaaVar = cbaVar2.P;
                        if (!qaaVar.a) {
                            qaa qaaVar2 = cbaVar2.N;
                            if (qaaVar2 != null) {
                                qaaVar.a = true;
                                qaaVar2.a = true;
                            } else {
                                qaaVar.a = true;
                            }
                            cbaVar2.g(true);
                            cbaVar2.e();
                            cbaVar2.O.a(cbaVar2);
                        }
                        taa taaVar2 = cbaVar2.f;
                        if (taaVar2 != null) {
                            taaVar2.a();
                            break;
                        }
                        break;
                    default:
                        cba cbaVar3 = taaVar.c.y;
                        qaa qaaVar3 = cbaVar3.P;
                        if (qaaVar3.a) {
                            qaa qaaVar4 = cbaVar3.N;
                            if (qaaVar4 != null) {
                                qaaVar3.a = false;
                                qaaVar4.a = false;
                            } else {
                                qaaVar3.a = false;
                            }
                            cbaVar3.g(true);
                            cbaVar3.e();
                            cbaVar3.O.a(cbaVar3);
                        }
                        taa taaVar3 = cbaVar3.f;
                        if (taaVar3 != null) {
                            taaVar3.a();
                            break;
                        }
                        break;
                }
            }
        });
        View l8Var = new l8(svb.H8, cbaVar.s, uaaVar.getContext());
        l8Var.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, n0f.o(-1, 8));
        String M0 = fg6.M0(z ? 2131744098 : 2131744041, null);
        b83 b83Var = cbaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        qwb.X(textView, svb.j5, b83Var);
        textView.setPadding(ul.M(13.0f), ul.M(8.0f), ul.M(13.0f), ul.M(8.0f));
        textView.setText(M0);
        textView.setTag(R.id.fit_width_tag, 1);
        textView.setMaxWidth(ul.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, n0f.o(-1, -2));
    }
}
