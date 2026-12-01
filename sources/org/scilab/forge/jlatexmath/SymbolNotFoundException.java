package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class SymbolNotFoundException extends JMathTeXException {
    private static final long serialVersionUID = -3005021333407670912L;

    public SymbolNotFoundException(String str) {
        super(sw6.o("There's no symbol with the name '", str, "' defined in 'TeXSymbols.xml'!"));
    }
}
