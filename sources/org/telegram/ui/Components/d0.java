package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d0 extends lc9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public q49 h;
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

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // sc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        if (pd9Var.f == 0) {
            int i2 = i - 1;
            xub xubVar = (xub) ((ArrayList) this.e.get(i2)).get(0);
            int c = xubVar.e == xtb.Ee ? 0 : xubVar.c();
            xqb xqbVar = (xqb) pd9Var.a;
            xqbVar.a.setText((CharSequence) this.f.get(i2));
            xqbVar.b = c;
            xqbVar.setWillNotDraw(c == 0);
            xqbVar.invalidate();
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View xqbVar;
        Context context = this.c;
        if (i != 0) {
            xqbVar = new View(context);
            xqbVar.setLayoutParams(new bd9(-1, ol.M(56.0f)));
        } else {
            xqbVar = new xqb(context);
            xqbVar.setLayoutParams(new bd9(-1, -2));
        }
        return new wb9(xqbVar);
    }
}
