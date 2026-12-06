package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d0 extends be9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public j69 h;
    public String n;
    public final /* synthetic */ ThemeEditorView.EditorAlert r;

    public d0(ThemeEditorView.EditorAlert editorAlert, Context context) {
        this.r = editorAlert;
        this.c = context;
    }

    public static CharSequence E(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String trim = str.trim();
        String lowerCase = trim.toLowerCase();
        int i = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(str2, i);
            if (indexOf == -1) {
                break;
            }
            int length = str2.length() + indexOf;
            if (i != 0) {
                if (i != indexOf + 1) {
                    spannableStringBuilder.append((CharSequence) trim.substring(i, indexOf));
                }
            } else if (indexOf != 0) {
                spannableStringBuilder.append((CharSequence) trim.substring(0, indexOf));
            }
            String substring = trim.substring(indexOf, Math.min(trim.length(), length));
            if (substring.startsWith(" ")) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            String trim2 = substring.trim();
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) trim2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-11697229), length2, trim2.length() + length2, 33);
            i = length;
        }
        if (i != -1 && i < trim.length()) {
            spannableStringBuilder.append((CharSequence) trim.substring(i));
        }
        return spannableStringBuilder;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // ie9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        if (ef9Var.f == 0) {
            int i2 = i - 1;
            swb swbVar = (swb) ((ArrayList) this.e.get(i2)).get(0);
            int c = swbVar.e == svb.Ee ? 0 : swbVar.c();
            rsb rsbVar = (rsb) ef9Var.a;
            rsbVar.a.setText((CharSequence) this.f.get(i2));
            rsbVar.b = c;
            rsbVar.setWillNotDraw(c == 0);
            rsbVar.invalidate();
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View rsbVar;
        Context context = this.c;
        if (i != 0) {
            rsbVar = new View(context);
            rsbVar.setLayoutParams(new qe9(-1, ul.M(56.0f)));
        } else {
            rsbVar = new rsb(context);
            rsbVar.setLayoutParams(new qe9(-1, -2));
        }
        return new md9(rsbVar);
    }
}
