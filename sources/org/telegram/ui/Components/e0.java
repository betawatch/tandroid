package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e0 extends z79 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public ft8 h;
    public String n;
    public final /* synthetic */ ThemeEditorView.EditorAlert r;

    public e0(ThemeEditorView.EditorAlert editorAlert, Context context) {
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

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    @Override // d89
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // d89
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (z89Var.f == 0) {
            int i2 = i - 1;
            hwe hweVar = (hwe) ((ArrayList) this.e.get(i2)).get(0);
            int c = hweVar.e == eve.ye ? 0 : hweVar.c();
            dse dseVar = (dse) z89Var.a;
            dseVar.a.setText((CharSequence) this.f.get(i2));
            dseVar.b = c;
            dseVar.setWillNotDraw(c == 0);
            dseVar.invalidate();
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View dseVar;
        Context context = this.c;
        if (i != 0) {
            dseVar = new View(context);
            dseVar.setLayoutParams(new l89(-1, pm.M(56.0f)));
        } else {
            dseVar = new dse(context);
            dseVar.setLayoutParams(new l89(-1, -2));
        }
        return new k79(dseVar);
    }
}
