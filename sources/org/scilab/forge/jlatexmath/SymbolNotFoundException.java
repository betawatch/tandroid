package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class SymbolNotFoundException extends JMathTeXException {
    private static final long serialVersionUID = -3005021333407670912L;

    public SymbolNotFoundException(String str) {
        super(jg4.y("There's no symbol with the name '", str, "' defined in 'TeXSymbols.xml'!"));
    }
}
